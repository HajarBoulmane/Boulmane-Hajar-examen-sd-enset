import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { API, errorMessage } from '../../api';

@Component({
  selector: 'app-transfers',
  templateUrl: './transfers.component.html',
  styleUrl: './transfers.component.css'
})
export class TransfersComponent implements OnInit {
  transfers: any[] = [];
  beneficiaries: any[] = [];
  form: any = { beneficiaryId: '', sourceRib: '', amount: 0, description: '', type: 'NORMAL' };
  message = '';
  error = '';

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.http.get<any[]>(`${API}/queries/beneficiaries/all`).subscribe({ next: d => this.beneficiaries = d });
    this.load();
  }

  load() {
    this.http.get<any[]>(`${API}/queries/transfers/all`).subscribe({
      next: d => this.transfers = d,
      error: e => this.error = errorMessage(e)
    });
  }

  save() {
    this.message = ''; this.error = '';
    this.http.post(`${API}/commands/transfers/create`, this.form, { responseType: 'text' }).subscribe({
      next: id => {
        this.message = 'Virement créé : ' + id;
        setTimeout(() => this.load(), 500);
      },
      error: e => this.error = errorMessage(e)
    });
  }

  changeStatus(id: string, newStatus: string) {
    this.message = ''; this.error = '';
    this.http.put(`${API}/commands/transfers/updateStatus/${id}`, { newStatus }, { responseType: 'text' }).subscribe({
      next: () => {
        this.message = 'Statut mis à jour : ' + newStatus;
        setTimeout(() => this.load(), 500);
      },
      error: e => this.error = errorMessage(e)
    });
  }
}
