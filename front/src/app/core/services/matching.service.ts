import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class MatchingService {
  constructor(private http: HttpClient) {}

  matchesForVoyage(id: string, k: number = 5): Observable<any[]> {
    return this.http.get<any[]>(`/matching/voyages/${id}`, { params: { k } as any });
  }

  reindex(dataset: any[]): Observable<any> {
    return this.http.post<any>(`/matching/reindex`, { data: dataset });
  }
}
