import { Component, OnInit, OnDestroy } from '@angular/core';
import { ProductService } from '../../../service/product.service';
import { CartService } from '../../../service/cart.service';
import { Subscription } from 'rxjs';
import {ActivatedRoute} from '@angular/router';
import {AuthService} from '../../../service/security/auth.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-products',
  templateUrl: './products.component.html',
  styleUrls: ['./products.component.css']
})
export class ProductsComponent implements OnInit, OnDestroy {
  products: any[] = [];
  page = 1;
  size = 6;
  isLoading = false;
  totalElements = 0;

  private sub: Subscription = new Subscription();

  constructor(
    private productService: ProductService,
    private cartService: CartService,
    private route: ActivatedRoute,
    private authService: AuthService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      const catId = params.id;
      this.route.queryParams.subscribe(queryParams => {
        const searchName = queryParams.name;

        this.page = 1;

        if (searchName) {
          this.loadSearchResults(searchName);
        } else if (catId) {
          this.loadByCategory(catId);
        } else {

          this.loadProducts();
        }
      });
    });
  }

  loadProducts(): void {
    this.isLoading = true;
    this.productService.getAllProducts(this.page, this.size).subscribe({
      next: (res: any) => {
        this.products = res.products;
        this.totalElements = res.totalProducts;
        this.isLoading = false;
      },
      error: (err) => { this.isLoading = false; }
    });
  }

  loadByCategory(id: number): void {
    this.isLoading = true;
    this.products = [];


    this.productService.getProductsByCategory(id, this.page, this.size).subscribe({
      next: (res: any) => {
        this.products = res.products;
        this.totalElements = res.totalProducts;
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error API:', err);
        this.isLoading = false;
      }
    });
  }

  loadSearchResults(name: string): void {
    this.isLoading = true;
    this.products = [];
    this.productService.searchProductsByName(name, this.page, this.size).subscribe({
      next: (res: any) => {
        this.products = res.products || res.content || res;
        this.totalElements = res.totalProducts || res.totalElements || 0;
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Search Error:', err);
        this.isLoading = false;
      }
    });
  }

  addToCart(product: any): void {
    this.cartService.addToCart(product);
    alert(`${product.name} added to cart!`);
  }

  ngOnDestroy(): void {
    this.sub.unsubscribe();
  }

  isUserAdmin(): boolean {
    return this.authService.isUserAdmin();
  }

  trackByProductId(index: number, product: any): number {
    return product.id;
  }

  onPageChange(): void {
    const catId = this.route.snapshot.params['id'];
    const searchName = this.route.snapshot.queryParams['name'];

    if (searchName) {
      this.loadSearchResults(searchName);
    } else if (catId) {
      this.loadByCategory(catId);
    } else {
      this.loadProducts();
    }
  }

  onDeleteProduct(id: number): void {
    if (confirm('هل أنت متأكد من حذف هذا المنتج نهائياً؟')) {
      this.productService.deleteProduct(id).subscribe({
        next: () => {
          this.products = this.products.filter(p => p.id !== id);
          alert('تم الحذف بنجاح');
        },
        error: (err) => {
          console.error('Delete error:', err);
          alert('حدث خطأ أثناء الحذف، تأكد أن المنتج غير مرتبط بطلبات (Orders)');
        }
      });
    }
  }

  onEditProduct(product: any): void {
    console.log('--- Edit Button Triggered ---');
    console.log('Product Data:', product);

    if (!product || !product.id) {
      console.error('Error: Product ID is missing!');
      return;
    }

    this.router.navigate(['/edit-product', product.id])
      .then(success => {
        if (success) {
          console.log('Navigation Successful');
        } else {
          console.error('Navigation Failed! Check your App-Routing configuration.');
        }
      })
      .catch(err => {
        console.error('Routing Error:', err);
      });
  }
}
