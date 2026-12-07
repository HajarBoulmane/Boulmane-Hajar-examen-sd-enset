import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { BeneficiariesComponent } from './ui/beneficiaries/beneficiaries.component';
import { TransfersComponent } from './ui/transfers/transfers.component';
import { ChatComponent } from './ui/chat/chat.component';

const routes: Routes = [
  { path: '', redirectTo: 'beneficiaries', pathMatch: 'full' },
  { path: 'beneficiaries', component: BeneficiariesComponent },
  { path: 'transfers', component: TransfersComponent },
  { path: 'chat', component: ChatComponent }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule {}
