import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-register-employe',
  templateUrl: './register-employe.component.html',
  styleUrls: ['./register-employe.component.css']
})
export class RegisterEmployeComponent {
  email=''; token=''; password='';
  constructor(private http: HttpClient){}
  onSubmit(){
    this.http.post('/auth/register-employe',{email:this.email,token:this.token,password:this.password}).subscribe();
  }
}
