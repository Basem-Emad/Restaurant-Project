import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class OrderService {
  private readonly API_URL = `${environment.apiUrl}/orders`;

  constructor(private http: HttpClient) { }

  placeOrder(orderRequest: any): Observable<any> {
    const token = window.sessionStorage.getItem('TOKEN');
    const headers = new HttpHeaders().set('Authorization', `Bearer ${token}`);
    return this.http.post(`${this.API_URL}`, orderRequest, { headers });
  }

  getAllOrders(): Observable<any[]> {
    const token = window.sessionStorage.getItem('TOKEN');
    const headers = new HttpHeaders().set('Authorization', `Bearer ${token}`);
    return this.http.get<any[]>(`${this.API_URL}/my-orders`, { headers });
  }
}
