import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  isLogged = false;
  emailHint = '';
  constructor(private router: Router) {
    this.refreshAuth();
    window.addEventListener('storage', () => this.refreshAuth());
  }
  refreshAuth(){
    const t = localStorage.getItem('accessToken');
    this.isLogged = !!t;
    const email = localStorage.getItem('email') || '';
    this.emailHint = email;
  }
  goLogin(){ this.router.navigateByUrl('/auth'); }
  logout(){ localStorage.removeItem('accessToken'); localStorage.removeItem('email'); this.refreshAuth(); this.router.navigateByUrl('/'); }
}
