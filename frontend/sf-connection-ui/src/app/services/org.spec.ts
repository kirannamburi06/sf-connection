import { TestBed } from '@angular/core/testing';

import { Org } from './org';

describe('Org', () => {
  let service: Org;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Org);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
