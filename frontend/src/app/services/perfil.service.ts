import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

import { API_URL } from '../core/api.config';
import { Perfil, PerfilRequest } from '../models/perfil.models';

@Injectable({
  providedIn: 'root',
})
export class PerfilService {
  private readonly http = inject(HttpClient);
  private readonly url = `${API_URL}/perfil`;

  obtener(): Observable<Perfil> {
    return this.http.get<Perfil>(this.url);
  }

  actualizar(request: PerfilRequest): Observable<Perfil> {
    return this.http.put<Perfil>(this.url, request);
  }
}