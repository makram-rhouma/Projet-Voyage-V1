import { Component, OnInit } from '@angular/core';
import { ChartConfiguration } from 'chart.js';
import { VoyageService } from '../../core/services/voyage.service';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  totalVoyages = 0;
  matchesSuccessRate = 0.0; // placeholder

  barChartData: ChartConfiguration['data'] = {
    labels: [],
    datasets: [
      { data: [], label: 'Voyages par destination' }
    ]
  };
  barChartOptions: ChartConfiguration['options'] = {
    responsive: true,
    plugins: { legend: { display: true } }
  };

  constructor(private voyages: VoyageService) {}

  ngOnInit(): void {
    this.voyages.list().subscribe(list => {
      this.totalVoyages = list.length;
      const counts: Record<string, number> = {};
      list.forEach(v => {
        const key = v.destination || 'N/A';
        counts[key] = (counts[key] || 0) + 1;
      });
      this.barChartData.labels = Object.keys(counts);
      (this.barChartData.datasets[0].data as number[]) = Object.values(counts);
      // fake success rate demo
      this.matchesSuccessRate = this.totalVoyages ? Math.min(0.9, this.totalVoyages / 10) : 0;
    });
  }
}

