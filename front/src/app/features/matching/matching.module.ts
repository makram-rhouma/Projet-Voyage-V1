import { NgModule } from '@angular/core';
import { SharedModule } from '../../shared/shared.module';
import { MatchingComponent } from './matching.component';
import { MatchingRoutingModule } from './matching-routing.module';

@NgModule({
  declarations: [MatchingComponent],
  imports: [SharedModule, MatchingRoutingModule]
})
export class MatchingModule {}
