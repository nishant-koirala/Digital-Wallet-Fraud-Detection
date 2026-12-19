import { Component, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { TransactionService } from '../../services/transaction.service';
import { Router, RouterModule } from '@angular/router';
import { ToastService } from '../../services/toast.service';

@Component({
  selector: 'app-pay-bills',
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './pay-bills.html',
  styleUrl: './pay-bills.scss'
})
export class PayBills {
  private transactionService = inject(TransactionService);
  private router = inject(Router);
  private toastService = inject(ToastService);

  step = signal<'details' | 'pin' | 'otp'>('details');

  billerId = signal<string>('electricity');
  customerId = signal<string>('');
  amount = signal<number | null>(null);
  
  pin = signal<string>('');
  otp = signal<string>('');

  isSubmitting = signal(false);

  nextToPin() {
    if (!this.billerId() || !this.customerId() || !this.amount()) return;
    this.step.set('pin');
  }

  submitPayment() {
    if (!this.pin()) return;
    
    this.isSubmitting.set(true);
    
    this.transactionService.payBill(this.billerId(), this.customerId(), this.amount()!, this.pin(), this.otp()).subscribe({
      next: () => {
        this.isSubmitting.set(false);
        this.toastService.show('Bill paid successfully!', 'success');
        this.router.navigate(['/']);
      },
      error: (err: any) => {
        this.isSubmitting.set(false);
        const errMsg = err.error?.detail || '';
        
        if (errMsg.includes('OTP sent')) {
          this.toastService.show(errMsg, 'info');
          this.step.set('otp');
        } else {
          console.error('Bill payment failed', err);
          this.toastService.error(errMsg || 'Bill payment failed. Please try again.');
        }
      }
    });
  }
}
