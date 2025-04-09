import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { inject } from '@angular/core';
import { tap } from 'rxjs/operators';

@Injectable({providedIn: 'root'})
export class AuthService {

//   private baseUrl: string;
//   private httpClient: HttpClient;

//   constructor(private httpClient: HttpClient, private baseUrl: string) {
//       this.httpClient = httpClient;
//       this.baseUrl = baseUrl;
//   }

//   inject() {
      httpClient = inject(HttpClient);
      baseUrl = 'http://localhost:8080/api';
//   }

  signup(data: any) {
    return this.httpClient.post(`${this.baseUrl}/register`, data);
  }

  login(data: any) {
      return this.httpClient.post(`${this.baseUrl}/login`, data)
        .pipe(tap((result) => {
          localStorage.setItem('authUser', JSON.stringify(result));
        }));
  }

  logout() {
      localStorage.removeItem('authUser');
  }

  isLoggedIn() {
      return localStorage.getItem('authUser') !== null;
  }

}
