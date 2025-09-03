import { TestBed } from '@angular/core/testing';
import { InvitationsComponent } from './invitations.component';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { SharedModule } from '../../shared/shared.module';

describe('InvitationsComponent', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SharedModule, HttpClientTestingModule],
      declarations: [InvitationsComponent]
    }).compileComponents();
  });

  it('should create', () => {
    const fixture = TestBed.createComponent(InvitationsComponent);
    const comp = fixture.componentInstance;
    expect(comp).toBeTruthy();
  });
});
