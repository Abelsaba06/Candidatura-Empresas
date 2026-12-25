import { Routes } from '@angular/router';

import { authGuard } from './core/auth.guard';
import { Candidaturas } from './pages/candidaturas/candidaturas';
import { Login } from './pages/login/login';
import { Registro } from './pages/registro/registro';

export const routes: Routes = [
  { path: '', redirectTo: 'candidaturas', pathMatch: 'full' },
  { path: 'login', component: Login },
  { path: 'registro', component: Registro },
  {
    path: 'candidaturas',
    component: Candidaturas,
    canActivate: [authGuard],
  },
  { path: '**', redirectTo: 'candidaturas' },
];