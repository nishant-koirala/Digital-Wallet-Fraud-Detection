import { Component, OnInit, signal, computed, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { FraudService } from '../../services/fraud.service';
import { ToastService } from '../../services/toast.service';
import { ModalComponent } from '../../components/modal/modal.component';
import { LucideAngularModule, ShieldAlert } from 'lucide-angular';

interface FraudItem {
  id: string;
  walletId: string;
  rules: string[];
  riskScore: number;
  amount: number;
  flaggedAt: string;
  customerName: string;
  customerEmail: string;
  customerPhone: string;
}

const RULE_INFO: Record<string, { label: string; explain: string }> = {
  AMOUNT_THRESHOLD: {
    label: 'Unusual amount',
    explain: "The amount is much higher than this wallet's normal transfers."
  },
  VELOCITY: {
    label: 'Too many transfers',
    explain: "Many transfers in a short time compared with this wallet's usual pace."
  },
  GEO_MISMATCH: {
    label: 'Impossible travel',
    explain: 'The location changed faster than a person could realistically travel since the previous transfer.'
  },
  LOCATION_ANOMALY: {
    label: 'Unusual location',
    explain: "The transfer came from a location that does not match this wallet's usual activity."
  },
  DEVICE_ANOMALY: {
    label: 'New device',
    explain: 'The transfer came from a device not seen on this account before.'
  },
  MINOR_ESCALATION: {
    label: 'Warning signs added up',
    explain: 'Several smaller warning signs on this account together crossed the hold threshold.'
  }
};

@Component({
  selector: 'app-fraud-review',
  imports: [CommonModule, FormsModule, LucideAngularModule, ModalComponent],
  templateUrl: './fraud-review.html',
  styleUrl: './fraud-review.scss'
})
export class FraudReview implements OnInit {
  readonly quickNotes: string[] = [
    'Called the customer, confirmed it was them',
    'Customer denied making this transfer',
    'Could not reach the customer'
  ];
  readonly ShieldAlert = ShieldAlert;
  private fraudService = inject(FraudService);
  private toastService = inject(ToastService);
  filterRule = signal<string>('ALL');
  ruleOptions = Object.keys(RULE_INFO);
  items = signal<FraudItem[]>([]);
  currentPage = signal<number>(0);
  totalPages = signal<number>(1);
  loading = signal(true);
  loadError = signal(false);
  selected = signal<FraudItem | null>(null);
  note = signal('');
  submitting = signal(false);

  filteredItems = computed(() => {
    if (this.filterRule() === 'ALL') return this.items();
    return this.items().filter(i => i.rules.includes(this.filterRule()));
  });

  ngOnInit() {
    this.loadPending();
  }

  loadPending() {
    this.loading.set(true);
    this.loadError.set(false);
    this.fraudService.getPendingFlags(this.currentPage(), 10).subscribe({
      next: (res) => {
        const mapped = res.content.map(f => ({
          id: f.transactionId,
          walletId: f.walletId,
          rules: f.ruleTriggered
            .split(',')
            .map(rule => rule.trim().replace(/_ASYNC$/, ''))
            .filter(rule => rule.length > 0),
          riskScore: f.riskScore,
          amount: f.amount || 0,
          flaggedAt: f.flaggedAt,
          customerName: f.customerName ?? '',
          customerEmail: f.customerEmail ?? '',
          customerPhone: f.customerPhone ?? ''
        }));
        this.items.set(mapped);
        this.totalPages.set(res.totalPages || 1);
        this.loading.set(false);
      },
      error: (err) => {
        this.loading.set(false);
        this.loadError.set(true);
        this.toastService.error(err.error?.detail || 'Could not load flagged transactions.');
      }
    });
  }

  ruleLabel(code: string): string {
    return RULE_INFO[code]?.label || code.replace(/_/g, ' ');
  }

  ruleExplain(code: string): string {
    return RULE_INFO[code]?.explain || 'Flagged by a fraud rule.';
  }

  telLink(item: FraudItem): string {
    return `tel:${item.customerPhone.replace(/\s/g, '')}`;
  }

  mailLink(item: FraudItem): string {
    const name = item.customerName || 'there';
    const subject = 'Security check on your recent transfer';
    const body = `Hello ${name},\n\nWe are reviewing a transfer of Rs. ${item.amount.toFixed(2)} (reference ${item.id.slice(0, 8)}) from your wallet that was held for a security check. Please confirm whether you made this transfer.\n\nThank you.`;
    return `mailto:${item.customerEmail}?subject=${encodeURIComponent(subject)}&body=${encodeURIComponent(body)}`;
  }

  async copy(text: string, label: string) {
    try {
      await navigator.clipboard.writeText(text);
      this.toastService.success(`${label} copied`);
    } catch {
      this.toastService.error('Could not copy');
    }
  }

  useQuickNote(text: string) {
    const currentNote = this.note();
    this.note.set((currentNote ? `${currentNote}; ${text}` : text).slice(0, 500));
  }

  shortWallet(id: string): string {
    return id ? `${id.slice(0, 8)}…${id.slice(-4)}` : 'Unknown';
  }

  riskLevel(score: number): string {
    if (score >= 80) return 'high';
    if (score >= 40) return 'medium';
    return 'low';
  }

  timeAgo(dateString: string): string {
    const timestamp = new Date(dateString).getTime();
    if (!Number.isFinite(timestamp)) return 'just now';

    const elapsedSeconds = Math.max(0, Math.floor((Date.now() - timestamp) / 1000));
    if (elapsedSeconds < 60) return 'just now';

    const minutes = Math.floor(elapsedSeconds / 60);
    if (minutes < 60) return `${minutes} min ago`;

    const hours = Math.floor(minutes / 60);
    if (hours < 24) return `${hours} h ago`;

    return `${Math.floor(hours / 24)} d ago`;
  }

  prevPage() {
    if (this.currentPage() > 0) {
      this.currentPage.update(p => p - 1);
      this.loadPending();
    }
  }

  nextPage() {
    if (this.currentPage() < this.totalPages() - 1) {
      this.currentPage.update(p => p + 1);
      this.loadPending();
    }
  }

  openReview(item: FraudItem) {
    this.selected.set(item);
    this.note.set('');
  }

  closeReview() {
    this.selected.set(null);
  }

  decide(action: 'approve' | 'reject') {
    const item = this.selected();
    if (!item || this.submitting()) return;

    this.submitting.set(true);
    const note = this.note().trim() || undefined;
    const request = action === 'approve'
      ? this.fraudService.approve(item.id, note)
      : this.fraudService.reject(item.id, note);

    request.subscribe({
      next: () => {
        this.removeItem(item.id);
        this.closeReview();
        this.toastService.success(action === 'approve' ? 'Transaction approved' : 'Transaction blocked');
        this.submitting.set(false);
      },
      error: (err) => {
        this.toastService.error(err.error?.detail || `Failed to ${action === 'approve' ? 'approve' : 'block'} transaction`);
        this.submitting.set(false);
      }
    });
  }

  private removeItem(id: string) {
    this.items.update(curr => curr.filter(i => i.id !== id));
  }
}
