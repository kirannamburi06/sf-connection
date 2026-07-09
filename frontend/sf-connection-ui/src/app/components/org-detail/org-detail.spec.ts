import { ComponentFixture, TestBed } from '@angular/core/testing';

import { OrgDetail } from './org-detail';

describe('OrgDetail', () => {
  let component: OrgDetail;
  let fixture: ComponentFixture<OrgDetail>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [OrgDetail],
    }).compileComponents();

    fixture = TestBed.createComponent(OrgDetail);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
