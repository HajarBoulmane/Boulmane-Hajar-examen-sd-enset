import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { API, errorMessage } from '../../api';

@Component({
  selector: 'app-chat',
  templateUrl: './chat.component.html',
  styleUrl: './chat.component.css'
})
export class ChatComponent {
  question = '';
  loading = false;
  messages: { from: string, text: string }[] = [];

  constructor(private http: HttpClient) {}

  send() {
    const q = this.question.trim();
    if (!q) return;
    this.messages.push({ from: 'user', text: q });
    this.question = '';
    this.loading = true;
    this.http.get(`${API}/chat`, { params: { question: q }, responseType: 'text' }).subscribe({
      next: r => { this.messages.push({ from: 'bot', text: r }); this.loading = false; },
      error: e => { this.messages.push({ from: 'bot', text: errorMessage(e) }); this.loading = false; }
    });
  }
}
