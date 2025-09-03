import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-register-entreprise',
  templateUrl: './register-entreprise.component.html',
  styleUrls: ['./register-entreprise.component.css']
})
export class RegisterEntrepriseComponent {
  raisonSociale=''; emailAdmin=''; password='';
  constructor(private http: HttpClient){}
  onSubmit(){
    this.http.post('/auth/register-entreprise',{raisonSociale:this.raisonSociale,emailAdmin:this.emailAdmin,password:this.password}).subscribe();
  }
}
