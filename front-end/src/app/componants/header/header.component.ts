import { Component, OnInit } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { AuthService } from '../../../service/security/auth.service';
import { CartService } from '../../../service/cart.service';

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css']
})
export class HeaderComponent implements OnInit {

  totalSize = 0;
  totalPrice = 0;

  constructor(
    private router: Router,
    private route: ActivatedRoute,
    public authService: AuthService,
    private cartService: CartService
  ) {}

  ngOnInit(): void {
    this.cartService.cartItems$.subscribe(items => {
      this.totalSize = items.reduce((sum, item) => sum + item.quantity, 0);
      this.totalPrice = items.reduce((sum, item) => sum + (item.price * item.quantity), 0);
    });
  }

  search(value: string) {
    if (value && value.trim() !== '') {
      this.router.navigate(['/products'], { queryParams: { name: value } });
    } else {
      this.router.navigate(['/products']);
    }
  }

  isUserLogin(): boolean {
    return !!window.sessionStorage.getItem('TOKEN');
  }

  isUserAdmin(): boolean {
    return this.authService.isUserAdmin();
  }

  logout() {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
