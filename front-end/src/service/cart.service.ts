import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CartService {
  private cartItems: any[] = [];

  public cartItems$ = new BehaviorSubject<any[]>([]);

  constructor() {
    const savedCart = localStorage.getItem('cart');
    if (savedCart) {
      this.cartItems = JSON.parse(savedCart);
      this.cartItems$.next(this.cartItems);
    }
  }

  addToCart(product: any) {
    const existingItem = this.cartItems.find(item => item.id === product.id);
    if (existingItem) {
      existingItem.quantity += 1;
    } else {
      this.cartItems.push({ ...product, quantity: 1 });
    }
    this.saveAndPublish();
  }

  private saveAndPublish() {
    localStorage.setItem('cart', JSON.stringify(this.cartItems));
    this.cartItems$.next(this.cartItems);
  }

  clearCart() {
    this.cartItems = [];
    localStorage.removeItem('cart');
    this.cartItems$.next([]);
  }

  getCartTotal() {
    return this.cartItems.reduce((total, item) => total + (item.price * item.quantity), 0);
  }
}
