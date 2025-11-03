import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { StorageService } from './storage.service';

const AUTH_API = 'http://localhost:8080/api/auth';

const httpOptions = {
  headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
};

@Injectable({
  providedIn: 'root',
})
export class AuthService {

  private isAuthenticated = false; // Maintain the authentication status

  constructor(private http: HttpClient ,private storageService: StorageService
    ) {}

  getUserRoles(): Observable<string[]> {
    return this.http.get<string[]>(`${AUTH_API}/user/roles`);
  }

    // Add a method to check if the user is authenticated
    isAuthenticatedUser(): boolean {
      return this.isAuthenticated;
    }
    setAuthenticationStatus(status: boolean) {
      this.isAuthenticated = status;
    }


  login(username: string, password: string): Observable<any> {
    // Simulate a successful login
    this.isAuthenticated = true;

    return this.http.post(
      AUTH_API + '/signin',
      {
        username,
        password,
      },
      httpOptions
    );
  }

  register(username: string, email: string, password: string, role:string[]): Observable<any> {
    return this.http.post(
      AUTH_API + '/signup',
      {
        username,
        email,
        password,
        role
      },
      httpOptions
    );
  }

  registerCandidat(username: string, email: string, password: string): Observable<any> {
    return this.http.post(
      AUTH_API + '/signup/candidat',
      {
        username,
        email,
        password,
      },
      httpOptions
    );
  }

  logout(): Observable<any> {
    return this.http.post(AUTH_API + '/signout', {},httpOptions);
  }

  hasRole(expectedRole: string): boolean {
    return this.storageService.getUser()?.roles.includes(expectedRole);
  }
}
