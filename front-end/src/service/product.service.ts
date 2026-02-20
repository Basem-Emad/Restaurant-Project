import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable, BehaviorSubject } from 'rxjs';
import { environment } from 'src/app/../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  private readonly API_URL = `${environment.apiUrl}/api/customer`;
  public loading$ = new BehaviorSubject<boolean>(false);

  constructor(private http: HttpClient) { }

  getAllProducts(page: number, size: number): Observable<any> {
    this.loading$.next(true);
    const params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());

    return this.http.get(`${this.API_URL}/products`, { params });
  }

  getProductsByCategory(categoryId: number, page: number, size: number): Observable<any> {
    return this.http.get(`${this.API_URL}/products`, {
      params: {
        categoryId: categoryId.toString(),
        page: page.toString(),
        size: size.toString()
      }
    });
  }

  deleteProduct(id: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiUrl}/api/admin/products/${id}`);
  }

  getProductById(id: number): Observable<any> {
    return this.http.get(`${environment.apiUrl}/api/customer/products/${id}`);
  }

  updateProduct(productDto: any): Observable<any> {
    return this.http.put(`${environment.apiUrl}/api/admin/products`, productDto);
  }

  createProduct(productDto: any): Observable<any> {
    return this.http.post(`${environment.apiUrl}/api/admin/products`, productDto);
  }

  searchProductsByName(name: string, page: number, size: number): Observable<any> {
    this.loading$.next(true);
    const params = new HttpParams()
      .set('key', name)
      .set('page', (page).toString())
      .set('size', size.toString());
    return this.http.get(`${this.API_URL}/products`, { params });
  }
}
