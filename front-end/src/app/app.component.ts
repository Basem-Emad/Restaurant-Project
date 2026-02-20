import { Component } from '@angular/core';
import { AuthService } from '../service/security/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {

  constructor(private authService: AuthService, public router: Router) { }

  isUserLogin(): boolean {
    return !!window.sessionStorage.getItem('TOKEN');
  }

  logout() {
    this.authService.logout();
  }
}
