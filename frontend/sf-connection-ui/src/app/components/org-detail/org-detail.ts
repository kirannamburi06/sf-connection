import { Component, computed, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { SalesforceDataService } from '../../services/salesforce-data';
import { FormsModule } from '@angular/forms';
import { getFriendlyHttpErrorMessage } from '../../utils/http-error-message';

interface MetadataComponent {
  fullName: string;
  lastModifiedDate: string | null;
  lastModifiedByName: string | null;
}

interface PageResponse<T> {
  content: T[];
  number: number;
  totalElements: number;
  totalPages: number;
}

@Component({
  selector: 'app-org-detail',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './org-detail.html',
})
export class OrgDetail implements OnInit {
  private route = inject(ActivatedRoute);
  private dataService = inject(SalesforceDataService);

  orgName = this.route.snapshot.paramMap.get('orgName')!;
  metadataTypes = signal<string[]>([]);
  loading = signal(false);
  metadataError = signal<string | null>(null);

  selectedType = signal<string | null>(null);
  components = signal<MetadataComponent[]>([]);
  componentsLoading = signal(false);
  componentsError = signal<string | null>(null);

  currentPage = signal(0);
  totalPages = signal(0);
  totalElements = signal(0);
  pageSize = signal(20);

  searchTerm = signal('');

  filteredTypes = computed(() =>
    this.metadataTypes().filter((type) =>
      type.toLowerCase().includes(this.searchTerm().toLowerCase()),
    ),
  );

  onPageSizeChange(newSize: number): void {
    this.pageSize.set(newSize);
    this.currentPage.set(0);
    this.fetchComponents();
  }

  ngOnInit(): void {
    this.loadMetadata();
  }

  loadMetadata(): void {
    this.loading.set(true);
    this.metadataError.set(null);
    this.dataService.describeMetadata(this.orgName, '67.0').subscribe({
      next: (data) => {
        this.metadataTypes.set(data);
        this.loading.set(false);
      },
      error: (error) => {
        this.metadataTypes.set([]);
        this.metadataError.set(
          getFriendlyHttpErrorMessage(
            error,
            'We could not load the metadata types for this org. Please try again.',
          ),
        );
        this.loading.set(false);
      },
    });
  }

  selectType(type: string): void {
    this.selectedType.set(type);
    this.currentPage.set(0);
    this.componentsError.set(null);
    this.fetchComponents();
  }

  fetchComponents(): void {
    const type = this.selectedType();

    if (!type) {
      this.components.set([]);
      this.totalPages.set(0);
      this.totalElements.set(0);
      return;
    }

    this.componentsLoading.set(true);
    this.componentsError.set(null);
    this.dataService
      .listComponents(this.orgName, type, '67.0', this.currentPage(), this.pageSize())
      .subscribe({
        next: (page: PageResponse<MetadataComponent>) => {
          this.components.set(page.content ?? []);
          this.currentPage.set(page.number ?? 0);
          this.totalElements.set(page.totalElements ?? 0);
          this.totalPages.set(page.totalPages ?? 0);
          this.componentsLoading.set(false);
        },
        error: (error) => {
          this.components.set([]);
          this.totalPages.set(0);
          this.totalElements.set(0);
          this.componentsError.set(
            getFriendlyHttpErrorMessage(
              error,
              'We could not load the components for this metadata type. Please try again.',
            ),
          );
          this.componentsLoading.set(false);
        },
      });
  }

  nextPage(): void {
    if (this.currentPage() < this.totalPages() - 1) {
      this.currentPage.update((p) => p + 1);
      this.fetchComponents();
    }
  }

  previousPage(): void {
    if (this.currentPage() > 0) {
      this.currentPage.update((p) => p - 1);
      this.fetchComponents();
    }
  }

  refresh(): void {
    const type = this.selectedType();

    if (!type) {
      return;
    }

    this.dataService.syncComponents(this.orgName, type, '67.0').subscribe(() => {
      this.currentPage.set(0);
      this.fetchComponents();
    });
  }
}
