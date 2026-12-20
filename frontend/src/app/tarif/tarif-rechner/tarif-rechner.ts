import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';

import { PreisBox } from '../preis-box/preis-box';

@Component({
  imports: [RouterOutlet, RouterLink, RouterLinkActive, PreisBox],
  selector: 'app-tarif-rechner',
  styleUrl: './tarif-rechner.css',
  templateUrl: './tarif-rechner.html',
})
export class TarifRechner {}
