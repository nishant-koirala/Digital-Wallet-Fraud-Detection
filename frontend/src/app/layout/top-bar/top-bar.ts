import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { LucideAngularModule, Wallet, LogOut, ShieldCheck, CheckCircle2 } from 'lucide-angular';

@Component({
  selector: 'app-top-bar',
  standalone: true,
  imports: [CommonModule, RouterModule, LucideAngularModule],
  templateUrl: './top-bar.html',
  styleUrl: './top-bar.scss'
})
export class TopBar {
  authService = inject(AuthService);
  
  // Icons
  Wallet = Wallet;
  LogOut = LogOut;
  ShieldCheck = ShieldCheck;
  CheckCircle2 = CheckCircle2;

  logout() {
    this.authService.logout();
  }
}
