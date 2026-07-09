import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { environment } from '../../environments/environment';
import { Observable } from 'rxjs';
import { SalesforceOrg } from '../models/salesforce-org';

@Service()
export class OrgService {
  private baseUrl = `${environment.apiBaseUrl}/orgs`;

  private http: HttpClient = inject(HttpClient);

  getAllOrgs(): Observable<SalesforceOrg[]> {
    return this.http.get<SalesforceOrg[]>(this.baseUrl);
  }

  registerOrg(
    orgName: string,
    orgType: string,
    authEndpoint: string,
    consumerKey: string,
    consumerSecret: string,
  ): void {
    const params = new URLSearchParams({
      orgName,
      orgType,
      authEndpoint,
      consumerKey,
      consumerSecret,
    });

    window.location.href = `${this.baseUrl}/init?${params.toString()}`;
  }
}
