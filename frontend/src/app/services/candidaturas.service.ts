import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { AnalisisEncaje } from '../models/analisis.models';

import { API_URL } from '../core/api.config';
import {
  Candidatura,
  CandidaturaRequest,
} from '../models/candidatura.models';

@Injectable({ providedIn: 'root' })
export class CandidaturasService {
  private readonly http = inject(HttpClient);
  private readonly url = `${API_URL}/candidaturas`;

  listar(): Observable<Candidatura[]> {
    return this.http.get<Candidatura[]>(this.url);
  }

  crear(request: CandidaturaRequest): Observable<Candidatura> {
    return this.http.post<Candidatura>(this.url, request);
  }

  actualizar(
    id: number,
    request: CandidaturaRequest,
  ): Observable<Candidatura> {
    return this.http.put<Candidatura>(`${this.url}/${id}`, request);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
  analizar(id: number): Observable<AnalisisEncaje> {
    return this.http.post<AnalisisEncaje>(`${this.url}/${id}/analisis`, {});
  }
}