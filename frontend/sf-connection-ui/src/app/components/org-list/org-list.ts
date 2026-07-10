import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { OrgService } from '../../services/org';
import { SalesforceOrg } from '../../models/salesforce-org';
import { getFriendlyHttpErrorMessage } from '../../utils/http-error-message';

@Component({
  selector: 'app-org-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './org-list.html',
})
export class OrgListComponent implements OnInit {
  private orgService = inject(OrgService);
  orgs = signal<SalesforceOrg[]>([]);
  loading = signal(false);
  errorMessage = signal<string | null>(null);

  ngOnInit(): void {
    this.loadOrgs();
  }

  loadOrgs(): void {
    this.loading.set(true);
    this.errorMessage.set(null);

    this.orgService.getAllOrgs().subscribe({
      next: (data) => {
        this.orgs.set(data);
        this.loading.set(false);
      },
      error: (error) => {
        this.orgs.set([]);
        this.errorMessage.set(
          getFriendlyHttpErrorMessage(
            error,
            'We could not load the registered orgs. Please try again.',
          ),
        );
        this.loading.set(false);
      },
    });
  }

  unregister(orgName: string): void {
    if (!confirm(`Unregister ${orgName}?`)) return;

    this.errorMessage.set(null);

    this.orgService.unregisterOrg(orgName).subscribe({
      next: () => {
        this.orgs.update((list) => list.filter((o) => o.orgName !== orgName));
      },
      error: (error) => {
        this.errorMessage.set(
          getFriendlyHttpErrorMessage(
            error,
            'We could not unregister the selected org. Please try again.',
          ),
        );
      },
    });
  }
}
