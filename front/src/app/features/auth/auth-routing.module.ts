import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './login.component';
import { RegisterEntrepriseComponent } from './register-entreprise.component';
import { RegisterEmployeComponent } from './register-employe.component';

const routes: Routes = [
  { path: '', component: LoginComponent },
  { path: 'register-entreprise', component: RegisterEntrepriseComponent },
  { path: 'register-employe', component: RegisterEmployeComponent },
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class AuthRoutingModule {}
