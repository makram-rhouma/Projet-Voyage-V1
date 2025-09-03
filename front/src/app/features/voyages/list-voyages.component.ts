import { Component, OnInit } from '@angular/core';
import { VoyageService, Voyage } from '../../core/services/voyage.service';

@Component({
  selector: 'app-list-voyages',
  templateUrl: './list-voyages.component.html',
  styleUrls: ['./list-voyages.component.css']
})
export class ListVoyagesComponent implements OnInit {
  voyages: Voyage[] = [];
  displayedColumns = ['destination', 'from', 'to', 'actions'];
  filterDestination = '';

  constructor(private voyagesSvc: VoyageService, private router: import('@angular/router').Router) {}

  ngOnInit() {
    this.refresh();
  }

  refresh() {
    const params = this.filterDestination ? { destination: this.filterDestination } : {};
    this.voyagesSvc.list(params).subscribe((res) => (this.voyages = res));
  }

  viewMatches(v: Voyage){
    if(!v.id){ return; }
    this.router.navigate(['/matching'], { queryParams: { voyageId: v.id } });
  }

  remove(v: Voyage){
    if(!v.id){ return; }
    if(confirm('Supprimer ce voyage ?')){
      this.voyagesSvc.delete(v.id).subscribe(() => this.refresh());
    }
  }
}

