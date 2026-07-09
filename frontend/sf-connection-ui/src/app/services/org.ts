import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { environment } from '../../environments/environment';
import { Observable } from 'rxjs';
import { SalesforceOrg } from '../models/salesforce-org';
import { RegisterOrgRequest } from '../models/register-org-request';
import { RegisterOrgResponse } from '../models/register-org-response';

@Service()
export class OrgService {
  private baseUrl = `${environment.apiBaseUrl}/orgs`;

  private http: HttpClient = inject(HttpClient);

  getAllOrgs(): Observable<SalesforceOrg[]> {
    return this.http.get<SalesforceOrg[]>(this.baseUrl);
  }

  registerOrg(request: RegisterOrgRequest): Observable<RegisterOrgResponse> {
    return this.http.post<RegisterOrgResponse>(`${this.baseUrl}/init`, request);
  }

  unregisterOrg(orgName: string): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${orgName}`);
  }
}
