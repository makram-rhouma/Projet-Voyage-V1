import { TestBed } from '@angular/core/testing';
import { ListVoyagesComponent } from './list-voyages.component';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { SharedModule } from '../../shared/shared.module';

describe('ListVoyagesComponent', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SharedModule, HttpClientTestingModule],
      declarations: [ListVoyagesComponent]
    }).compileComponents();
  });

  it('should create', () => {
    const fixture = TestBed.createComponent(ListVoyagesComponent);
    const comp = fixture.componentInstance;
    expect(comp).toBeTruthy();
  });
});
