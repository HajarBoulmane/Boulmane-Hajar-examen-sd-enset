import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { API, errorMessage } from '../../api';

@Component({
  selector: 'app-beneficiaries',
  templateUrl: './beneficiaries.component.html',
  styleUrl: './beneficiaries.component.css'
})
export class BeneficiariesComponent implements OnInit {
  beneficiaries: any[] = [];
  form: any = { name: '', firstName: '', rib: '', personType: 'PHYSICAL' };
  message = '';
  error = '';

  constructor(private http: HttpClient) {}

  ngOnInit() { this.load(); }

  load() {
    this.http.get<any[]>(`${API}/queries/beneficiaries/all`).subscribe({
      next: d => this.beneficiaries = d,
      error: e => this.error = errorMessage(e)
    });
  }

  save() {
    this.message = ''; this.error = '';
    this.http.post(`${API}/commands/beneficiaries/create`, this.form, { responseType: 'text' }).subscribe({
      next: id => {
        this.message = 'Bénéficiaire créé : ' + id;
        setTimeout(() => this.load(), 500);
      },
      error: e => this.error = errorMessage(e)
    });
  }
}
