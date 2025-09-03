import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ChatbotService {
  constructor(private http: HttpClient) {}
  chat(prompt: string): Observable<{ reply: string }>{
    return this.http.post<{ reply: string }>(`/matching/chat`, { prompt });
  }
}
