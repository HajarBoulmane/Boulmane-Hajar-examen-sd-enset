import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { provideHttpClient } from '@angular/common/http';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { BeneficiariesComponent } from './ui/beneficiaries/beneficiaries.component';
import { TransfersComponent } from './ui/transfers/transfers.component';
import { ChatComponent } from './ui/chat/chat.component';

@NgModule({
  declarations: [AppComponent, BeneficiariesComponent, TransfersComponent, ChatComponent],
  imports: [BrowserModule, AppRoutingModule, FormsModule],
  providers: [provideHttpClient()],
  bootstrap: [AppComponent]
})
export class AppModule {}
