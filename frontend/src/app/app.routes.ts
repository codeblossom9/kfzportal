import { Routes } from '@angular/router';

import { Start } from './start/start';
import { Abschluss } from './tarif/abschluss/abschluss';
import { FahrerSchritt } from './tarif/fahrer-schritt/fahrer-schritt';
import { FahrzeugSchritt } from './tarif/fahrzeug-schritt/fahrzeug-schritt';
import { SchutzSchritt } from './tarif/schutz-schritt/schutz-schritt';
import { TarifRechner } from './tarif/tarif-rechner/tarif-rechner';
import { Zusammenfassung } from './tarif/zusammenfassung/zusammenfassung';
import { VertragSeite } from './vertrag/vertrag-seite/vertrag-seite';

export const routes: Routes = [
  { path: '', component: Start, title: 'kfzportal' },
  {
    path: 'tarif',
    component: TarifRechner,
    children: [
      { path: '', redirectTo: 'fahrzeug', pathMatch: 'full' },
      { path: 'fahrzeug', component: FahrzeugSchritt, title: 'Fahrzeug · kfzportal' },
      { path: 'fahrer', component: FahrerSchritt, title: 'Fahrer · kfzportal' },
      { path: 'schutz', component: SchutzSchritt, title: 'Schutz · kfzportal' },
      { path: 'zusammenfassung', component: Zusammenfassung, title: 'Zusammenfassung · kfzportal' },
      { path: 'abschluss', component: Abschluss, title: 'Abschluss · kfzportal' },
    ],
  },
  { path: 'vertrag/:vertragsnummer', component: VertragSeite, title: 'Ihr Vertrag · kfzportal' },
  { path: '**', redirectTo: '' },
];
