import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MaterialModule } from './material.module';
import { NgChartsModule } from 'ng2-charts';

@NgModule({
  exports: [CommonModule, FormsModule, ReactiveFormsModule, MaterialModule, NgChartsModule],
})
export class SharedModule {}
