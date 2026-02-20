import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from 'src/environments/environment';

@Component({
  selector: 'app-admin-contacts',
  templateUrl: './admin-contacts.component.html',
  styleUrls: ['./admin-contacts.component.css']
})
export class AdminContactsComponent implements OnInit {
  messages: any[] = [];

  constructor(private http: HttpClient) { }

  ngOnInit(): void {
    this.loadMessages();
  }

  loadMessages() {
    this.http.get<any[]>(`${environment.apiUrl}/contact/all`).subscribe(data => {
      this.messages = data;
    });
  }

  onReply(msg: any) {
    if (!msg.newReplyText || msg.newReplyText.trim() === '') {
      alert('من فضلك اكتب الرد أولاً');
      return;
    }

    const url = `${environment.apiUrl}/contact/${msg.id}/reply`;

    this.http.patch(url, msg.newReplyText).subscribe({
      next: (res: any) => {
        msg.adminReply = res.adminReply;
        msg.replied = true;
        alert('تم إرسال الرد بنجاح!');
      },
      error: (err) => {
        console.error('Reply error:', err);
        alert('حدث خطأ أثناء إرسال الرد');
      }
    });
  }
}
