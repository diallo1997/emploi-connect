import { Injectable } from '@angular/core';
import { User } from '../models/user.model';

const USER_KEY = 'auth-user';

@Injectable({
  providedIn: 'root'
})

export class StorageService {
  // private tokenKey = 'token-key';
  // private userKey = 'your-user-key';

  constructor() {}

  // setToken(token: string) {
  //   localStorage.setItem(this.tokenKey, token);
  // }
  // getToken(): string | null {
  //   return localStorage.getItem(this.tokenKey);
  // }

  // setUser(user: any): void {
  //   localStorage.setItem(USER_KEY, JSON.stringify(user));
  // }

  // getUser2(): any {
  //   const user = localStorage.getItem(USER_KEY);
  //   return user ? JSON.parse(user) : null;
  // }

  // clearStorage() {
  //   localStorage.removeItem(this.tokenKey);
  //   localStorage.removeItem(USER_KEY);
  // }

  // @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
  clean(): void {
    window.sessionStorage.clear();
  }

  public saveUser(user: User): void {
    window.sessionStorage.removeItem(USER_KEY);
    window.sessionStorage.setItem(USER_KEY, JSON.stringify(user));
  }

  public getUser(): any {
    const user = window.sessionStorage.getItem(USER_KEY);
    return user ? JSON.parse(user) : {};
  }

  public isLoggedIn(): boolean {
    const user = window.sessionStorage.getItem(USER_KEY);
    if (user) {
      return true;
    }
    return false;
  }
}
