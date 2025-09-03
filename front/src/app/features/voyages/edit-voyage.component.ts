import { Component } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { VoyageService } from '../../core/services/voyage.service';

@Component({
  selector: 'app-edit-voyage',
  templateUrl: './edit-voyage.component.html',
  styleUrls: ['./edit-voyage.component.css']
})
export class EditVoyageComponent {
  form = this.fb.group({
    destination: ['', Validators.required],
    from: [''],
    to: [''],
    objectif: [''],
    domaine: ['']
  });

  constructor(private fb: FormBuilder, private voyages: VoyageService, private router: Router) {}

  onSubmit() {
    if (this.form.invalid) return;
    this.voyages.create(this.form.value as any).subscribe(res => {
      this.router.navigateByUrl('/voyages');
    });
  }
}

