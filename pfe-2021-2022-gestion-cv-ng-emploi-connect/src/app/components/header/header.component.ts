import { Component } from '@angular/core';
import { AuthService } from '../../services/auth.service';
import { StorageService } from '../../services/storage.service';
import { Router } from '@angular/router';
import { User } from '../../models/user.model';
import { Toast, ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css'],
})
export class HeaderComponent {
  isLoggedIn = false; //s'il est connecter
  showAdminBoard = false; //si c'est un admin
  showModeratorBoard = false; //si c'est un moderateur
  showCandidatBoard = false; //si c'est un moderateur
  user: User = new User();


  constructor(
    private storageService: StorageService,
    private authService: AuthService,
    private router: Router,
    private toast: ToastrService
  ) {
    this.router.events.subscribe((event) => {
      if(event.constructor.name === "NavigationEnd"){
          this.isLoggedIn = this.storageService.isLoggedIn();
          if (this.isLoggedIn) {
            this.user = this.storageService.getUser();
            if (this.user && this.user.roles) {
              this.showAdminBoard = this.user.roles.includes('ROLE_ADMIN');
              this.showModeratorBoard = this.user.roles.includes('ROLE_RECRUTEUR');
              this.showCandidatBoard = this.user.roles.includes('ROLE_CANDIDAT');
            }
          }
      }
    })
  }

  ngOnInit(): void {
    this.isLoggedIn = this.storageService.isLoggedIn();
    if (this.isLoggedIn) {
      this.user = this.storageService.getUser();

      if (this.user && this.user.roles) {
        this.showAdminBoard = this.user.roles.includes('ROLE_ADMIN');
        this.showModeratorBoard = this.user.roles.includes('ROLE_MODERATOR');
        this.showCandidatBoard = this.user.roles.includes('ROLE_CANDIDAT');
      }
    }
  }


  logout(): void {
    this.authService.logout().subscribe({
      next: (res) => {
        this.isLoggedIn = false;
        this.storageService.clean();
        this.router.navigateByUrl('/login');
        this.toast.success('Déconnexion réussie');      },
      error: (err) => {
        console.log(err);
      },
    });
  }

  // private reloadPage(): void {
  //   window.location.reload();
  // }

  hasRole(expectedRole: string): boolean {
    return this.user.roles.includes(expectedRole);
  }
}
