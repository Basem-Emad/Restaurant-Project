import { Component } from '@angular/core';
import { AuthService } from '../../../service/security/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-signup',
  templateUrl: './signup.component.html',
  styleUrls: ['./signup.component.css']
})
export class SignupComponent {
  signupRequest = { name: '', email: '', password: '' };
  messageAr = '';
  messageEn = '';
  isLoading = false;

  constructor(private authService: AuthService, private router: Router) {}

  onSignup() {

    if (!this.signupRequest.name || !this.signupRequest.password) {
      this.messageAr = 'برجاء إدخال اسم المستخدم وكلمة المرور';
      this.messageEn = 'Please enter username and password';
      return;
    }

    this.isLoading = true;

    const payload = {
      username: this.signupRequest.name,
      password: this.signupRequest.password
    };

    this.authService.signup(payload).subscribe({
      next: (res) => {
        this.isLoading = false;
        alert('Account Created Successfully!');
        this.router.navigateByUrl('/login');
      },
      error: (err) => {
        this.isLoading = false;
        console.error('Signup Error Details:', err);

        if (err.status === 400) {
          this.messageAr = 'البيانات غير صالحة أو المستخدم موجود بالفعل';
          this.messageEn = 'Invalid data or user already exists';
        } else {
          this.messageAr = 'حدث خطأ في الخادم';
          this.messageEn = 'Server error occurred';
        }
      }
    });
  }
}
