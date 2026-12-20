import { CurrencyPipe } from '@angular/common';
import { Component, computed, inject } from '@angular/core';

import { TarifFormular } from '../tarif-formular';

@Component({
  imports: [CurrencyPipe],
  selector: 'app-preis-box',
  styleUrl: './preis-box.css',
  templateUrl: './preis-box.html',
})
export class PreisBox {
  protected readonly formular = inject(TarifFormular);

  /** true, wenn der angezeigte Preis zu einer monatlichen Zahlweise gehört */
  protected readonly monatlich = computed(() => {
    const preis = this.formular.preis();
    return preis.art === 'ok' && preis.anfrage.zahlweise === 'MONATLICH';
  });
}
