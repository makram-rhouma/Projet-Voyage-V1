import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export type Role = 'EMPLOYE' | 'ENTREPRISE_ADMIN' | 'SUPER_ADMIN';

export interface LoginRequest {
  email: string;
  role: Role;
  entrepriseId?: string;
}

export interface LoginResponse {
  accessToken: string;
  refreshToken: string;
}

@Injectable({ providedIn: 'root' })
export class AuthService {
  constructor(private http: HttpClient) {}

  login(payload: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>('/auth/login', payload);
  }

  refresh(refreshToken: string): Observable<{ accessToken: string }> {
    return this.http.post<{ accessToken: string }>('/auth/refresh', { refreshToken });
  }

  logout(): void {
    localStorage.removeItem('accessToken');
    localStorage.removeItem('email');
  }
}
