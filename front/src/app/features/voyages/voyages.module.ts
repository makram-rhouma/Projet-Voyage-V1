import { NgModule } from '@angular/core';
import { SharedModule } from '../../shared/shared.module';
import { VoyagesRoutingModule } from './voyages-routing.module';
import { ListVoyagesComponent } from './list-voyages.component';
import { EditVoyageComponent } from './edit-voyage.component';

@NgModule({
  declarations: [ListVoyagesComponent, EditVoyageComponent],
  imports: [SharedModule, VoyagesRoutingModule]
})
export class VoyagesModule {}
