import { HttpClient } from '@angular/common/http';
import { computed, inject, Injectable, signal } from '@angular/core';
import { Observable, tap } from 'rxjs';

import {
  AuthResponse,
  LoginRequest,
  RegistroRequest,
  UsuarioSesion,
} from '../models/auth.models';
import { API_URL } from './api.config';

const TOKEN_KEY = 'candidaturas.token';
const USUARIO_KEY = 'candidaturas.usuario';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly http = inject(HttpClient);

  readonly usuario = signal<UsuarioSesion | null>(this.leerUsuario());
  readonly estaAutenticado = computed(
    () => this.usuario() !== null && this.token !== null,
  );

  get token(): string | null {
    return localStorage.getItem(TOKEN_KEY);
  }

  registrar(request: RegistroRequest): Observable<AuthResponse> {
    return this.http
      .post<AuthResponse>(`${API_URL}/auth/registro`, request)
      .pipe(tap((respuesta) => this.guardarSesion(respuesta)));
  }

  login(request: LoginRequest): Observable<AuthResponse> {
    return this.http
      .post<AuthResponse>(`${API_URL}/auth/login`, request)
      .pipe(tap((respuesta) => this.guardarSesion(respuesta)));
  }

  logout(): void {
    localStorage.removeItem(TOKEN_KEY);
    localStorage.removeItem(USUARIO_KEY);
    this.usuario.set(null);
  }

  private guardarSesion(respuesta: AuthResponse): void {
    const usuario: UsuarioSesion = {
      nombre: respuesta.nombre,
      email: respuesta.email,
    };

    localStorage.setItem(TOKEN_KEY, respuesta.token);
    localStorage.setItem(USUARIO_KEY, JSON.stringify(usuario));
    this.usuario.set(usuario);
  }

  private leerUsuario(): UsuarioSesion | null {
    const guardado = localStorage.getItem(USUARIO_KEY);

    if (!guardado) {
      return null;
    }

    try {
      return JSON.parse(guardado) as UsuarioSesion;
    } catch {
      localStorage.removeItem(USUARIO_KEY);
      return null;
    }
  }
}