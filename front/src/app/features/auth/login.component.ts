import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService, Role } from '../../core/services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  email = '';
  role: Role = 'EMPLOYE';

  constructor(private auth: AuthService, private router: Router) {}

  onSubmit() {
    this.auth.login({ email: this.email, role: this.role }).subscribe((res) => {
      localStorage.setItem('accessToken', res.accessToken);
      localStorage.setItem('email', this.email);
      this.router.navigateByUrl('/');
    });
  }
}

