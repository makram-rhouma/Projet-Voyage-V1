import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Invitation {
  id?: string;
  email: string;
  voyageId: string;
  status?: 'PENDING' | 'SENT' | 'ACCEPTED' | 'DECLINED';
}

@Injectable({ providedIn: 'root' })
export class InvitationVoyageService {
  constructor(private http: HttpClient) {}

  list(): Observable<Invitation[]> {
    return this.http.get<Invitation[]>('/invitations-voyage');
  }

  create(inv: Invitation): Observable<Invitation> {
    return this.http.post<Invitation>('/invitations-voyage', inv);
  }
}
