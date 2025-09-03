import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './core/guards/auth.guard';

const routes: Routes = [
  { path: '', loadChildren: () => import('./features/dashboard/dashboard.module').then(m => m.DashboardModule) },
  // Backward-compatibility: redirect /login -> /auth
  { path: 'login', redirectTo: 'auth', pathMatch: 'full' },
  { path: 'auth', loadChildren: () => import('./features/auth/auth.module').then(m => m.AuthModule) },
  { path: 'voyages', loadChildren: () => import('./features/voyages/voyages.module').then(m => m.VoyagesModule), canActivate: [AuthGuard] },
  { path: 'matching', loadChildren: () => import('./features/matching/matching.module').then(m => m.MatchingModule), canActivate: [AuthGuard] },
  { path: 'chat', loadChildren: () => import('./features/chatbot/chatbot.module').then(m => m.ChatbotModule), canActivate: [AuthGuard] },
  { path: 'invitations', loadChildren: () => import('./features/invitations/invitations.module').then(m => m.InvitationsModule), canActivate: [AuthGuard] },
  { path: 'profil', loadChildren: () => import('./features/profil/profil.module').then(m => m.ProfilModule), canActivate: [AuthGuard] },
  { path: 'forum', loadChildren: () => import('./features/forum/forum.module').then(m => m.ForumModule), canActivate: [AuthGuard] },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule {}
