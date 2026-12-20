import { Routes } from '@angular/router';

import { Start } from './start/start';
import { FahrerSchritt } from './tarif/fahrer-schritt/fahrer-schritt';
import { FahrzeugSchritt } from './tarif/fahrzeug-schritt/fahrzeug-schritt';
import { SchutzSchritt } from './tarif/schutz-schritt/schutz-schritt';

export const routes: Routes = [
  { path: '', component: Start, title: 'kfzportal' },
  { path: 'tarif/fahrzeug', component: FahrzeugSchritt, title: 'Fahrzeug · kfzportal' },
  { path: 'tarif/fahrer', component: FahrerSchritt, title: 'Fahrer · kfzportal' },
  { path: 'tarif/schutz', component: SchutzSchritt, title: 'Schutz · kfzportal' },
  { path: '**', redirectTo: '' },
];
