import { NgModule } from '@angular/core';
import { SharedModule } from '../../shared/shared.module';
import { ForumRoutingModule } from './forum-routing.module';
import { PostsComponent } from './posts.component';

@NgModule({
  declarations: [PostsComponent],
  imports: [SharedModule, ForumRoutingModule]
})
export class ForumModule {}
