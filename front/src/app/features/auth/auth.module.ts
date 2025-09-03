import { NgModule } from '@angular/core';
import { SharedModule } from '../../shared/shared.module';
import { AuthRoutingModule } from './auth-routing.module';
import { LoginComponent } from './login.component';
import { RegisterEntrepriseComponent } from './register-entreprise.component';
import { RegisterEmployeComponent } from './register-employe.component';

@NgModule({
  declarations: [LoginComponent, RegisterEntrepriseComponent, RegisterEmployeComponent],
  imports: [SharedModule, AuthRoutingModule]
})
export class AuthModule {}
