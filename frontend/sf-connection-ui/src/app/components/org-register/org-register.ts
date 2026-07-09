import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { OrgService } from '../../services/org';

@Component({
  selector: 'app-org-register',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './org-register.html',
})
export class OrgRegister {
  private orgService = inject(OrgService);

  orgName = '';
  orgType = 'DEV';
  authEndpoint = 'https://login.salesforce.com';
  consumerKey = '';
  consumerSecret = '';

  submit(): void {
    this.orgService.registerOrg(
      this.orgName,
      this.orgType,
      this.authEndpoint,
      this.consumerKey,
      this.consumerSecret,
    );
  }
}
