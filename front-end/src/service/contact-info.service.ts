import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ContactInfoService {

  private apiUrl = 'http://localhost:9090/contact';

  constructor(private http: HttpClient) { }

  getAllMessages(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/all`);
  }

  sendReply(id: number, reply: string): Observable<any> {
    return this.http.patch<any>(`${this.apiUrl}/${id}/reply`, reply);
  }
}
