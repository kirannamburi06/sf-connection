import { Component, computed, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { OrgService } from '../../services/org';
import { getFriendlyHttpErrorMessage } from '../../utils/http-error-message';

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
  isSubmitting = signal(false);
  errorMessage = signal<string | null>(null);
  authEndpoint = computed(() =>
    this.orgType() === 'SANDBOX' ? 'https://test.salesforce.com' : 'https://login.salesforce.com',
  );

  submit(): void {
    this.errorMessage.set(null);
    this.isSubmitting.set(true);

    this.orgService
      .registerOrg({
        orgName: this.orgName,
        orgType: this.orgType(),
        authEndpoint: this.authEndpoint(),
      })
      .subscribe({
        next: (response) => {
          this.isSubmitting.set(false);
          window.location.href = response.authorizationUrl;
        },
        error: (error) => {
          this.isSubmitting.set(false);
          this.errorMessage.set(
            getFriendlyHttpErrorMessage(
              error,
              'We could not start the registration. Please try again.',
            ),
          );
        },
      });
  }
}
