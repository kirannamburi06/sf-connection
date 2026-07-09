import { Service, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

@Service()
export class SalesforceDataService {
  private http = inject(HttpClient);
  private baseUrl = `${environment.apiBaseUrl}/orgs`;

  describeMetadata(orgName: string, apiVersion: string): Observable<string[]> {
    return this.http.get<string[]>(
      `${this.baseUrl}/metadata/describe?orgName=${orgName}&apiVersion=${apiVersion}`,
    );
  }
}
