import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Observable, BehaviorSubject } from 'rxjs';
import { tap } from 'rxjs/operators';
import { environment } from 'src/app/../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private readonly AUTH_URL = `${environment.apiUrl}/auth`;

  public loading$ = new BehaviorSubject<boolean>(false);

  constructor(private http: HttpClient, private router: Router) { }

  login(loginRequest: any): Observable<any> {
    this.loading$.next(true);
    return this.http.post<any>(`${this.AUTH_URL}/login`, loginRequest).pipe(
      tap({
        next: (res) => {

          if (res && res.token) {
            window.sessionStorage.setItem('TOKEN', res.token);

            if (res.userRoles && res.userRoles.length > 0) {
              window.sessionStorage.setItem('USER_ROLE', res.userRoles[0]);
            }

            if (res.id) {
              window.sessionStorage.setItem('USER_ID', res.id.toString());
            }
          }
          this.loading$.next(false);
        },
        error: (err) => {
          console.error('Login Error:', err);
          this.loading$.next(false);
        }
      })
    );
  }

  signup(signupRequest: any): Observable<any> {
    return this.http.post(`${this.AUTH_URL}/sign-up`, signupRequest);
  }

  logout(): void {
    window.sessionStorage.clear();
    this.router.navigateByUrl('/login');
  }

  isUserAdmin(): boolean {
    const role = window.sessionStorage.getItem('USER_ROLE');
    return role === 'ROLE_ADMIN';
  }
}
