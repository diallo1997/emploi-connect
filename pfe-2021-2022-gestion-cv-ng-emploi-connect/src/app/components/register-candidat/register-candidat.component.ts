import { Component, OnInit } from '@angular/core';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';
import { NgForm } from '@angular/forms';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-register-candidat',
  templateUrl: './register-candidat.component.html',
  styleUrls: ['./register-candidat.component.css']
})
export class RegisterCandidatComponent {
  form = {
    username: '',
    email: '',
    password: '',
    confirmPassword: '',
    acceptTerms: false,
  };
  isSuccessful = false;
  isSignUpFailed = false;
  errorMessage = '';
  role = ['candidat'];


  constructor(
    private authService: AuthService,
    private router: Router,
    private toastr: ToastrService
  ) {}

  ngOnInit(): void {}

  onSubmit() {
    const { username, email, password} = this.form;
    this.authService.register(username, email, password,this.role).subscribe({
      next: (data) => {
        this.isSuccessful = true;
        this.isSignUpFailed = false;
        this.router.navigateByUrl('/login');
        this.toastr.success('Inscription réussie');
      },
      error: (err) => {
        this.errorMessage = err.error.message;
        this.isSignUpFailed = true;
        this.toastr.error(err.error.message);
      },
    });
  }

  onReset(form: NgForm): void {
    form.reset();
  }
}
