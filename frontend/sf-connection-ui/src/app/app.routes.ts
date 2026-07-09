import { Routes } from '@angular/router';
import { OrgListComponent } from './components/org-list/org-list';
import { OrgRegister } from './components/org-register/org-register';
import { OrgDetail } from './components/org-detail/org-detail';

export const routes: Routes = [
  { path: '', component: OrgListComponent },
  { path: 'register', component: OrgRegister },
  { path: 'orgs/:orgName', component: OrgDetail },
];
