import { TestBed } from '@angular/core/testing';
import { EditVoyageComponent } from './edit-voyage.component';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { SharedModule } from '../../shared/shared.module';
import { RouterTestingModule } from '@angular/router/testing';

describe('EditVoyageComponent', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SharedModule, HttpClientTestingModule, RouterTestingModule],
      declarations: [EditVoyageComponent]
    }).compileComponents();
  });

  it('should create', () => {
    const fixture = TestBed.createComponent(EditVoyageComponent);
    const comp = fixture.componentInstance;
    expect(comp).toBeTruthy();
  });
});
