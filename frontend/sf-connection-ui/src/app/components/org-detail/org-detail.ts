import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { SalesforceDataService } from '../../services/salesforce-data';

@Component({
  selector: 'app-org-detail',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './org-detail.html',
})
export class OrgDetail implements OnInit {
  private route = inject(ActivatedRoute);
  private dataService = inject(SalesforceDataService);

  orgName = this.route.snapshot.paramMap.get('orgName')!;
  metadataTypes = signal<string[]>([]);
  loading = signal(false);

  ngOnInit(): void {
    this.loadMetadata();
  }

  loadMetadata(): void {
    this.loading.set(true);
    this.dataService.describeMetadata(this.orgName, '67.0').subscribe({
      next: (data) => {
        this.metadataTypes.set(data);
        this.loading.set(false);
      },
      error: () => this.loading.set(false),
    });
  }
}
