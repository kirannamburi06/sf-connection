import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { OrgService } from '../../services/org';
import { computed } from '@angular/core';

@Component({
  selector: 'app-org-register',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './org-register.html',
})
export class OrgRegister {
  private orgService = inject(OrgService);

  orgName = '';
  orgType = signal('DEV');
  authEndpoint = computed(() =>
    this.orgType() === 'SANDBOX' ? 'https://test.salesforce.com' : 'https://login.salesforce.com',
  );

  submit(): void {
    this.orgService
      .registerOrg({
        orgName: this.orgName,
        orgType: this.orgType(),
        authEndpoint: this.authEndpoint(),
      })
      .subscribe({
        next: (response) => {
          window.location.href = response.authorizationUrl;
        },
        error: (err) => {
          console.error('Registration failed', err);
          const message = 'Registration failed. Please try again.';
          alert(message);
        },
      });
  }
}
