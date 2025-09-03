import { Component } from '@angular/core';
import { MatchingService } from '../../core/services/matching.service';

@Component({
  selector: 'app-matching',
  templateUrl: './matching.component.html',
  styleUrls: ['./matching.component.css']
})
export class MatchingComponent {
  voyageId = '';
  k = 5;
  results: any[] = [];

  constructor(private matching: MatchingService) {}

  ngOnInit(){
    const params = new URLSearchParams(location.search);
    const vid = params.get('voyageId');
    if(vid){ this.voyageId = vid; this.search(); }
  }

  search() {
    if (!this.voyageId) return;
    this.matching.matchesForVoyage(this.voyageId, this.k).subscribe(res => this.results = res);
  }
}

