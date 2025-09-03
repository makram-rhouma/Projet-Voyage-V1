import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ListVoyagesComponent } from './list-voyages.component';
import { EditVoyageComponent } from './edit-voyage.component';

const routes: Routes = [
  { path: '', component: ListVoyagesComponent },
  { path: 'new', component: EditVoyageComponent },
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class VoyagesRoutingModule {}
