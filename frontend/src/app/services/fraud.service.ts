import { environment } from '../../environments/environment';
import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';

export interface FraudFlagDto {
  transactionId: string;
  ruleTriggered: string;
  riskScore: number;
  transactionStatus: string;
  amount: number;
  flaggedAt: string;
  walletId: string;
  customerName?: string | null;
  customerEmail?: string | null;
  customerPhone?: string | null;
}

@Injectable({
  providedIn: 'root'
})
export class FraudService {
  private http = inject(HttpClient);
  private baseUrl = environment.apiUrl + '/fraud-flags';

  getPendingFlags(page: number = 0, size: number = 10) {
    return this.http.get<{ content: FraudFlagDto[]; totalPages: number }>(`${this.baseUrl}/pending?page=${page}&size=${size}`);
  }

  approve(transactionId: string, note?: string) {
    return this.http.post<any>(`${this.baseUrl}/${transactionId}/approve`, { note: note || null });
  }

  reject(transactionId: string, note?: string) {
    return this.http.post<any>(`${this.baseUrl}/${transactionId}/reject`, { note: note || null });
  }
}

