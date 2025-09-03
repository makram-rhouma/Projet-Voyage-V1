import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Voyage {
  id?: string;
  destination: string;
  from?: string;
  to?: string;
  objectif?: string;
  domaine?: string;
}

@Injectable({ providedIn: 'root' })
export class VoyageService {
  constructor(private http: HttpClient) {}

  create(voyage: Voyage): Observable<{ id: string }> {
    return this.http.post<{ id: string }>('/voyages', voyage);
    
  }

  list(params?: { destination?: string; from?: string; to?: string }): Observable<Voyage[]> {
    return this.http.get<Voyage[]>('/voyages', { params: params as any });
  }

  update(id: string, voyage: Partial<Voyage>): Observable<{ id: string; updated: boolean }> {
    return this.http.put<{ id: string; updated: boolean }>(`/voyages/${id}`, voyage);
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`/voyages/${id}`);
  }

  matches(id: string): Observable<any[]> {
    return this.http.get<any[]>(`/voyages/${id}/matches`);
  }
}
