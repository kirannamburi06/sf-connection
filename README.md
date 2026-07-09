# SFConnection

A Spring Boot + Angular application for connecting to and managing multiple Salesforce orgs (Dev, Sandbox, Production) via the Salesforce SOAP APIs (Partner API & Metadata API), using OAuth 2.0 Authorization Code flow for authentication.

Built as a learning/practice project to understand Salesforce API integration patterns ahead of production work involving Salesforce DevOps tooling.

## Features

- **Multi-org support** — register and manage multiple Salesforce orgs (Dev, Sandbox, Production) from a single app
- **OAuth 2.0 Authorization Code flow** — secure org registration via browser-based Salesforce login/consent, no passwords ever touch the backend
- **Refresh token management** — access tokens are generated on-demand from stored refresh tokens; handles Salesforce's refresh token rotation automatically
- **SOAP API integration** — uses Salesforce's `force-wsc`, `force-partner-api`, and `force-metadata-api` libraries
  - Query records (Partner API / SOQL)
  - Describe org metadata types (Metadata API)
- **Angular frontend** — simple, clean UI to register orgs, view connection status, run queries, and browse metadata types
- **Org lifecycle management** — register, re-authorize (on token expiry), and unregister orgs

## Tech Stack

**Backend**
- Java 21, Spring Boot 4
- Spring Data JPA + PostgreSQL
- Spring WebFlux (`WebClient`) for OAuth HTTP calls
- Salesforce `force-wsc` / `force-partner-api` / `force-metadata-api` (SOAP)
- Lombok

**Frontend**
- Angular 22 (standalone components, signals)
- Bootstrap 5

## Architecture

```
Angular UI  ──HTTP──▶  Spring Boot Controllers
                              │
                              ▼
                       Spring Boot Services
                    ┌──────────┴──────────┐
                    │                     │
            OAuth Token Service    Salesforce Connection
            (WebClient / REST)     Factory (WSC / SOAP)
                    │                     │
                    ▼                     ▼
            PostgreSQL (org config,   Salesforce Org
            refresh tokens)           (Partner / Metadata API)
```

### OAuth Flow (Authorization Code)

1. Frontend calls `POST /api/orgs/init` with org details (name, type, Consumer Key/Secret) → saves a `PENDING` row → browser redirects to Salesforce login
2. User logs in and approves access on Salesforce's consent screen
3. Salesforce redirects to `GET /oauth/callback?code=...&state=<orgName>`
4. Backend exchanges the `code` for an `access_token` + `refresh_token` (server-to-server call)
5. Org row updated: `status = CONNECTED`, `refreshToken` and `instanceUrl` stored
6. Backend redirects browser back to the Angular app

From then on, every API call to that org fetches a fresh access token from the stored refresh token — no user credentials are ever re-requested.

## Prerequisites

- Java 21+
- Node.js + Angular CLI (`npm install -g @angular/cli`)
- PostgreSQL running locally
- A Salesforce org with a Connected App configured:
  - OAuth enabled, Callback URL set to `http://localhost:8080/oauth/callback`
  - Scopes: `api`, `refresh_token, offline_access`
  - Refresh Token Policy: **valid until revoked** (not "immediately expire")

## Setup

### Backend

1. Create a PostgreSQL database and update `src/main/resources/application.yml`:
   ```yaml
   spring:
     datasource:
       url: jdbc:postgresql://localhost:5432/<your_db>
       username: <your_username>
       password: <your_password>
     jpa:
       hibernate:
         ddl-auto: update
   ```
2. Run the app:
   ```bash
   ./mvnw spring-boot:run
   ```
   Backend runs on `http://localhost:8080`.

### Frontend

```bash
cd sf-connection-ui
npm install
ng serve
```
Frontend runs on `http://localhost:4200` and proxies `/api` calls to the backend (see `proxy.conf.json`).

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/orgs` | List all registered orgs |
| GET | `/api/orgs/init` | Start OAuth registration/re-authorization for an org |
| GET | `/oauth/callback` | OAuth redirect target — completes token exchange |
| DELETE | `/api/orgs/{orgName}` | Unregister an org |
| GET | `/api/orgs/{orgName}/contacts` | Query Contacts from the org (Partner API) | (Not implemented in frontend)
| GET | `/api/orgs/{orgName}/metadata?apiVersion=` | List metadata types (Metadata API `describeMetadata`) |

## Known Limitations / Next Steps

- Consumer Secret is currently stored/passed without encryption — needs field-level encryption before any real deployment
- No PKCE implementation yet (currently disabled at the Connected App level for simplicity)

## Learning Context

This project was built to understand:
- Salesforce SOAP vs REST APIs, WSDL, and the `force-wsc` / `force-partner-api` / `force-metadata-api` libraries
- OAuth 2.0 flows (Username-Password, Authorization Code, JWT Bearer) and why Salesforce is deprecating legacy auth mechanisms (SOAP `login()`, Username-Password flow) in favor of OAuth-based, certificate/consent-driven flows
- Multi-org credential management patterns, similar in spirit to how Salesforce DevOps tools manage connections across customer orgs
