import { TestBed } from '@angular/core/testing';

import { SalesforceData } from './salesforce-data';

describe('SalesforceData', () => {
  let service: SalesforceData;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(SalesforceData);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
