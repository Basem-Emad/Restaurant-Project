import { Component, OnInit, OnDestroy } from '@angular/core';
import { CartService } from '../../../service/cart.service';
import { OrderService } from '../../../service/order.service';
import { Router } from '@angular/router';
import { Subscription } from 'rxjs';

@Component({
  selector: 'app-card-details',
  templateUrl: './card-details.component.html',
  styleUrls: ['./card-details.component.css']
})
export class CardDetailsComponent implements OnInit, OnDestroy {
  items: any[] = [];
  private sub: Subscription = new Subscription();

  constructor(
    private cartService: CartService,
    private orderService: OrderService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.sub.add(
      this.cartService.cartItems$.subscribe(data => {
        this.items = data;
      })
    );
  }

  ngOnDestroy(): void {
    this.sub.unsubscribe();
  }

  addProduct(item: any) {
    this.cartService.addToCart(item);
  }

  decrementItem(item: any) {
    if (item.quantity > 1) {
      item.quantity--;
      this.updateLocalStorage();
    }
  }

  removeItem(item: any) {
    this.items = this.items.filter(i => i.id !== item.id);
    this.updateLocalStorage();
    this.cartService.cartItems$.next(this.items);
  }


  private updateLocalStorage() {
    localStorage.setItem('cart', JSON.stringify(this.items));
  }

  takeOrder(event?: Event) {
    if (event) {
      event.preventDefault();
      event.stopPropagation();
    }

    if (this.items.length === 0) {
      alert('سلة المشتريات فارغة!');
      return;
    }

    const orderRequest = {
      orderVms: this.items.map(item => ({
        id: item.id,
        quantity: item.quantity
      }))
    };

    console.log('Sending Order Request...', orderRequest);

    this.orderService.placeOrder(orderRequest).subscribe({
      next: (response) => {
        console.log('Order Success! Server Response:', response);

        this.router.navigate([
          '/order',
          'code', response.code,
          'size', response.totalNumber,
          'price', response.totalPrice
        ]);

        this.cartService.clearCart();
      },
      error: (err) => {
        console.error('HTTP Error Detail:', err);
        alert('فشل في إرسال الطلب، تأكد من اتصال الباك إند');
      }
    });
  }
}
