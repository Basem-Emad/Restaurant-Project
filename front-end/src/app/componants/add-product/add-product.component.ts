import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ProductService } from '../../../service/product.service';
import {CategoryService} from '../../../service/category.service';

@Component({
  selector: 'app-add-product',
  templateUrl: './add-product.component.html',
  styleUrls: ['./add-product.component.css']
})
export class AddProductComponent implements OnInit {

  product: any = {
    id: null,
    name: '',
    imagePath: '',
    description: '',
    price: 0,
    category: { id: null }
  };

  categories: any[] = [];
  isEditMode = false;

  constructor(
    private productService: ProductService,
    private categoryService: CategoryService,
    private route: ActivatedRoute,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.loadCategories();
    this.route.params.subscribe(params => {
      const id = params.id;
      if (id) {
        this.isEditMode = true;
        this.loadProduct(id);
      } else {
        this.isEditMode = false;
        this.product = {
          id: null,
          name: '',
          imagePath: '',
          description: '',
          price: 0,
          category: { id: this.categories.length > 0 ? this.categories[0].id : null }
        };
      }
    });
  }

  loadCategories() {
    this.categoryService.getAllCategories().subscribe({
      next: (res) => {
        this.categories = res;
        if (!this.isEditMode && this.categories.length > 0) {
          this.product.category.id = this.categories[0].id;
        }
      },
      error: (err) => console.error('Error loading categories', err)
    });
  }

  loadProduct(id: number) {
    this.productService.getProductById(id).subscribe({
      next: (res) => {
        this.product = res;
        if (!this.product.category) {
          this.product.category = { id: null };
        }
      },
      error: (err) => console.error('Error loading product', err)
    });
  }

  onSubmit() {
    const finalProductData = {
      ...this.product,
      category: {
        id: this.product.category.id
      }
    };

    console.log('Final Payload being sent:', finalProductData);
    if (this.isEditMode) {
      this.updateProduct(finalProductData);
    } else {
      this.addProduct(finalProductData);
    }
  }

  addProduct(data: any) {
    this.productService.createProduct(data).subscribe({
      next: (res) => {
        console.log('Response from server:', res);
        alert('تم إضافة المنتج بنجاح! | Product Added Successfully');
        this.router.navigateByUrl('/products');
      },
      error: (err) => {
        console.error('Add Error:', err);
        alert('فشلت عملية الإضافة، راجع بيانات الكاتيجوري');
      }
    });
  }

  updateProduct(data: any) {
    this.productService.updateProduct(data).subscribe({
      next: (res) => {
        console.log('Response from server:', res);
        alert('تم تعديل المنتج بنجاح! | Product Updated Successfully');
        this.router.navigateByUrl('/products');
      },
      error: (err) => {
        console.error('Update Error:', err);
        alert('حدث خطأ أثناء التعديل');
      }
    });
  }
}
