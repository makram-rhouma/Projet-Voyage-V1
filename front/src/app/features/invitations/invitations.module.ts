import { NgModule } from '@angular/core';
import { SharedModule } from '../../shared/shared.module';
import { InvitationsRoutingModule } from './invitations-routing.module';
import { InvitationsComponent } from './invitations.component';

@NgModule({
  declarations: [InvitationsComponent],
  imports: [SharedModule, InvitationsRoutingModule]
})
export class InvitationsModule {}
