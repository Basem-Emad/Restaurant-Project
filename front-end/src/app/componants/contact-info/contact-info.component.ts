import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'src/environments/environment';

@Component({
  selector: 'app-contact-info',
  templateUrl: './contact-info.component.html',
  styleUrls: ['./contact-info.component.css']
})
export class ContactInfoComponent implements OnInit {
  contactData = { name: '', email: '', subject: '', message: '' };
  historyMessages: any[] = [];

  constructor(private http: HttpClient) { }

  ngOnInit(): void {
    this.loadHistory();
  }

  loadHistory() {
    this.http.get<any[]>(`${environment.apiUrl}/contact/all`).subscribe(res => {
      this.historyMessages = res;
    });
  }

  sendMessage() {
    const url = `${environment.apiUrl}/contact`;
    this.http.put(url, this.contactData).subscribe({
      next: (res) => {
        alert('شكراً لرسالتك! تم الإرسال بنجاح.');
        this.contactData = { name: '', email: '', subject: '', message: '' };
        this.loadHistory();
      }
    });
  }
}
