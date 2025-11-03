import { Injectable } from '@angular/core';
import { ActivatedRouteSnapshot, CanActivate, Router, RouterStateSnapshot, UrlTree } from '@angular/router';
import { Observable } from 'rxjs';
import { AuthService } from '../services/auth.service';

@Injectable({
  providedIn: 'root'
})
export class RoleGuard implements CanActivate {
  constructor(private authService: AuthService, private router: Router) {}

  canActivate(
    next: ActivatedRouteSnapshot,
    state: RouterStateSnapshot): Observable<boolean | UrlTree> | Promise<boolean | UrlTree> | boolean | UrlTree {
    const expectedRole = next.data['expectedRole'];
    this
    if (this.authService.isAuthenticatedUser() && this.authService.hasRole(expectedRole)) {
      console.log('role guard');
      return true;
    }
    this.router.navigate(['/login']); // Redirect to a forbidden page if not authorized
    return false;
  }

  }
