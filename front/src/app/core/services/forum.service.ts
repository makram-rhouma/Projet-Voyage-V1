import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Post {
  id?: string;
  author?: string;
  content: string;
  likes?: number;
  dislikes?: number;
}

@Injectable({ providedIn: 'root' })
export class ForumService {
  constructor(private http: HttpClient) {}

  listPosts(): Observable<Post[]> {
    return this.http.get<Post[]>('/posts');
  }

  createPost(post: Post): Observable<Post> {
    return this.http.post<Post>('/posts', post);
  }

  like(id: string): Observable<void> {
    return this.http.post<void>(`/posts/${id}/like`, {});
  }

  dislike(id: string): Observable<void> {
    return this.http.post<void>(`/posts/${id}/dislike`, {});
  }

  comment(id: string, content: string): Observable<void> {
    return this.http.post<void>(`/posts/${id}/comments`, { content });
  }
}
