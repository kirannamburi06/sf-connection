import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { OrgService } from '../../services/org';
import { SalesforceOrg } from '../../models/salesforce-org';

@Component({
  selector: 'app-org-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './org-list.html',
})
export class OrgListComponent implements OnInit {
  private orgService = inject(OrgService);
  orgs = signal<SalesforceOrg[]>([]);

  ngOnInit(): void {
    this.orgService.getAllOrgs().subscribe((data) => this.orgs.set(data));
  }

  unregister(orgName: string): void {
    if (!confirm(`Unregister ${orgName}?`)) return;

    this.orgService.unregisterOrg(orgName).subscribe(() => {
      this.orgs.update((list) => list.filter((o) => o.orgName !== orgName));
    });
  }
}
