import { TestBed } from '@angular/core/testing';

import { Pokeboard } from './pokeboard';

describe('Pokeboard', () => {
  let service: Pokeboard;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Pokeboard);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
