import { Component, OnInit } from '@angular/core';
import { AuthService } from '../../../service/security/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {

  messageAr = '';
  messageEn = '';

  constructor(private authService: AuthService, private router: Router) { }

  ngOnInit(): void { }

  login(userName, password) {
    if (!this.validateInputs(userName, password)) {
      return;
    }


    const authRequest = { username: userName, password };

    this.authService.login(authRequest).subscribe({
      next: (response) => {
        window.sessionStorage.setItem('TOKEN', response.token);
        window.sessionStorage.setItem('username', response.username);
        window.sessionStorage.setItem('userRoles', JSON.stringify(response.userRoles));

        this.router.navigateByUrl('/products');
      },
      error: (errorResponse) => {
        this.messageAr = errorResponse.error?.bundleMessage?.message_ar || 'خطأ في الدخول';
        this.messageEn = errorResponse.error?.bundleMessage?.message_en || 'Login Error';
        setTimeout(() => {
          this.messageAr = '';
          this.messageEn = '';
        }, 3000);
      }
    });
  }

  validateInputs(userName, password): boolean {
    if (!userName || !password) {
      this.messageAr = 'من فضلك أدخل البيانات كاملة';
      this.messageEn = 'Please enter all credentials';
      return false;
    }
    return true;
  }
}
