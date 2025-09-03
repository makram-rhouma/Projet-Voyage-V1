import { Component, OnInit } from '@angular/core';
import { InvitationVoyageService, Invitation } from '../../core/services/invitation-voyage.service';

@Component({
  selector: 'app-invitations',
  templateUrl: './invitations.component.html',
  styleUrls: ['./invitations.component.css']
})
export class InvitationsComponent implements OnInit {
  invitations: Invitation[] = [];
  email = '';
  voyageId = '';

  constructor(private invs: InvitationVoyageService) {}

  ngOnInit() { this.refresh(); }

  refresh() {
    this.invs.list().subscribe(res => this.invitations = res);
  }

  send() {
    if (!this.email || !this.voyageId) return;
    this.invs.create({ email: this.email, voyageId: this.voyageId }).subscribe(() => {
      this.email = '';
      this.voyageId = '';
      this.refresh();
    });
  }
}

