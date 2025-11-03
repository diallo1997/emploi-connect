import { Component, OnInit } from '@angular/core';
import { AuthService } from '../../services/auth.service';
import { StorageService } from '../../services/storage.service';
import { Router } from '@angular/router';
import { ToastrService } from 'ngx-toastr';

import { User } from '../../models/user.model';
@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css'],
})
export class LoginComponent implements OnInit {

  form: { username: string | null; password: string | null } = {
    username: null,
    password: null,
  };
  isLoggedIn = false;
  isLoginFailed = false;
  errorMessage = '';
  user: User = new User();

  constructor(
    private authService: AuthService,
    private storageService: StorageService,
    private router: Router,
    private toastr: ToastrService
  ) {
  }

  ngOnInit(): void {
    this.isLoggedIn = this.storageService.isLoggedIn();
    if (this.isLoggedIn) {
      this.user = this.storageService.getUser();
      if (this.user && this.user.roles) {
        this.router.navigateByUrl('/home');
      }
    }
  }

  onSubmit(): void {
    const { username, password } = this.form;
    if (username && password) {
      this.authService.login(username, password).subscribe({
        next: (data) => this.handleLoginSuccess(data),
        error: (error) => this.handleLoginError(error),

      });
    }
  }

  private handleLoginSuccess(data: User): void {
    this.storageService.saveUser(data);
    this.isLoginFailed = false;
    this.isLoggedIn = true;
    this.user.roles = data.roles;
    this.authService.setAuthenticationStatus(true);

    if (this.authService.hasRole('ROLE_RECRUTEUR')) {
      this.router.navigateByUrl('/annonces');
      this.toastr.success('Connexion réussie Bienvenue');
      this.toastr.info('Vous êtes connecté en tant que ' + data.username);
    } else {
      this.router.navigateByUrl('/home');
      this.toastr.success('Connexion réussie Bienvenue');
      this.toastr.info('Vous êtes connecté en tant que ' + data.username);
    }


  }

  private handleLoginError(error: any): void {
    this.errorMessage = error.error.message;
    this.isLoginFailed = true;
    this.toastr.error('Erreur de connexion');
  }


  // private reloadPage(): void {
  //   window.location.reload();
  // }
}
