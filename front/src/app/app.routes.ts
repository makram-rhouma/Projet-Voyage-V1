import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', loadComponent: () => import('./features/dashboard/dashboard.component').then(m => m.DashboardComponent) },
  { path: 'login', loadComponent: () => import('./features/auth/login.component').then(m => m.LoginComponent) },
  { path: 'register-entreprise', loadComponent: () => import('./features/auth/register-entreprise.component').then(m => m.RegisterEntrepriseComponent) },
  { path: 'register-employe', loadComponent: () => import('./features/auth/register-employe.component').then(m => m.RegisterEmployeComponent) },
  { path: 'voyages', loadComponent: () => import('./features/voyages/list-voyages.component').then(m => m.ListVoyagesComponent) },
  { path: 'voyages/new', loadComponent: () => import('./features/voyages/edit-voyage.component').then(m => m.EditVoyageComponent) },
  { path: 'matching', loadComponent: () => import('./features/matching/matching.component').then(m => m.MatchingComponent) },
  { path: 'invitations', loadComponent: () => import('./features/invitations/invitations.component').then(m => m.InvitationsComponent) },
  { path: 'profil', loadComponent: () => import('./features/profil/profil.component').then(m => m.ProfilComponent) },
  { path: 'forum', loadComponent: () => import('./features/forum/posts.component').then(m => m.PostsComponent) },
];
