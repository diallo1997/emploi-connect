import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { LoginComponent } from '../components/login/login.component';
import { RegisterComponent } from '../components/register/register.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { PasswordPatternDirective } from '../directives/password-pattern.directive';
import { RegisterCandidatComponent } from '../components/register-candidat/register-candidat.component';


@NgModule({
  declarations: [
    LoginComponent,
    RegisterComponent,
    PasswordPatternDirective,
    RegisterCandidatComponent
  ],
  imports: [
    CommonModule,
    ReactiveFormsModule,
    FormsModule]
})
export class AuthModule { }
