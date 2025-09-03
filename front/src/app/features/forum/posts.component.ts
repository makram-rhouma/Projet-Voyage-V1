import { Component, OnInit } from '@angular/core';
import { ForumService, Post } from '../../core/services/forum.service';

@Component({
  selector: 'app-posts',
  templateUrl: './posts.component.html',
  styleUrls: ['./posts.component.css']
})
export class PostsComponent implements OnInit {
  posts: Post[] = [];
  newContent = '';

  constructor(private forum: ForumService) {}

  ngOnInit() {
    this.refresh();
  }

  refresh() {
    this.forum.listPosts().subscribe((res) => (this.posts = res));
  }

  create() {
    if (!this.newContent.trim()) return;
    this.forum.createPost({ content: this.newContent }).subscribe(() => {
      this.newContent = '';
      this.refresh();
    });
  }

  like(p: Post) { if (!p.id) return; this.forum.like(p.id).subscribe(() => this.refresh()); }
  dislike(p: Post) { if (!p.id) return; this.forum.dislike(p.id).subscribe(() => this.refresh()); }
}

