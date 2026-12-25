import { DatePipe } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import { Component, inject, OnInit, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { finalize } from 'rxjs';

import { AuthService } from '../../core/auth.service';
import {
  Candidatura,
  CandidaturaRequest,
  ESTADOS_CANDIDATURA,
  EstadoCandidatura,
} from '../../models/candidatura.models';
import { CandidaturasService } from '../../services/candidaturas.service';

@Component({
  selector: 'app-candidaturas',
  imports: [DatePipe, ReactiveFormsModule],
  templateUrl: './candidaturas.html',
  styleUrl: './candidaturas.css',
})
export class Candidaturas implements OnInit {
  private readonly formBuilder = inject(FormBuilder);
  private readonly authService = inject(AuthService);
  private readonly candidaturasService = inject(CandidaturasService);

  readonly usuario = this.authService.usuario;
  readonly estados = ESTADOS_CANDIDATURA;

  readonly candidaturas = signal<Candidatura[]>([]);
  readonly cargando = signal(true);
  readonly guardando = signal(false);
  readonly error = signal<string | null>(null);
  readonly mensaje = signal<string | null>(null);

  readonly formulario = this.formBuilder.nonNullable.group({
    empresa: ['', [Validators.required, Validators.maxLength(150)]],
    puesto: ['', [Validators.required, Validators.maxLength(150)]],
    url: ['', [Validators.maxLength(500)]],
    descripcion: [''],
    estado: ['GUARDADA' as EstadoCandidatura, [Validators.required]],
    fechaAplicacion: [''],
    notas: [''],
  });

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.cargando.set(true);
    this.error.set(null);

    this.candidaturasService
      .listar()
      .pipe(finalize(() => this.cargando.set(false)))
      .subscribe({
        next: (candidaturas) => this.candidaturas.set(candidaturas),
        error: (error: HttpErrorResponse) => {
          this.error.set(this.mensajeError(error, 'cargar tus candidaturas'));
        },
      });
  }

  crear(): void {
    if (this.formulario.invalid) {
      this.formulario.markAllAsTouched();
      return;
    }

    const valores = this.formulario.getRawValue();
    const request: CandidaturaRequest = {
      empresa: valores.empresa.trim(),
      puesto: valores.puesto.trim(),
      url: this.textoONulo(valores.url),
      descripcion: this.textoONulo(valores.descripcion),
      estado: valores.estado,
      fechaAplicacion: this.textoONulo(valores.fechaAplicacion),
      notas: this.textoONulo(valores.notas),
    };

    this.guardando.set(true);
    this.error.set(null);
    this.mensaje.set(null);

    this.candidaturasService
      .crear(request)
      .pipe(finalize(() => this.guardando.set(false)))
      .subscribe({
        next: (candidatura) => {
          this.candidaturas.update((actuales) => [
            candidatura,
            ...actuales,
          ]);
          this.formulario.reset({ estado: 'GUARDADA' });
          this.mensaje.set('Candidatura guardada correctamente.');
        },
        error: (error: HttpErrorResponse) => {
          this.error.set(this.mensajeError(error, 'guardar la candidatura'));
        },
      });
  }

  cambiarEstado(candidatura: Candidatura, evento: Event): void {
    const estado = (evento.target as HTMLSelectElement)
      .value as EstadoCandidatura;

    if (estado === candidatura.estado) {
      return;
    }

    const request = this.requestDesde(candidatura, estado);
    this.error.set(null);
    this.mensaje.set(null);

    this.candidaturasService.actualizar(candidatura.id, request).subscribe({
      next: (actualizada) => {
        this.candidaturas.update((actuales) =>
          actuales.map((actual) =>
            actual.id === actualizada.id ? actualizada : actual,
          ),
        );
        this.mensaje.set(
          `Estado actualizado a ${this.etiquetaEstado(actualizada.estado)}.`,
        );
      },
      error: (error: HttpErrorResponse) => {
        this.error.set(this.mensajeError(error, 'actualizar el estado'));
        this.cargar();
      },
    });
  }

  eliminar(candidatura: Candidatura): void {
    const confirmado = window.confirm(
      `¿Eliminar la candidatura de ${candidatura.puesto} en ${candidatura.empresa}?`,
    );

    if (!confirmado) {
      return;
    }

    this.error.set(null);
    this.mensaje.set(null);

    this.candidaturasService.eliminar(candidatura.id).subscribe({
      next: () => {
        this.candidaturas.update((actuales) =>
          actuales.filter((actual) => actual.id !== candidatura.id),
        );
        this.mensaje.set('Candidatura eliminada.');
      },
      error: (error: HttpErrorResponse) => {
        this.error.set(this.mensajeError(error, 'eliminar la candidatura'));
      },
    });
  }

  etiquetaEstado(estado: EstadoCandidatura): string {
    return (
      this.estados.find((opcion) => opcion.valor === estado)?.etiqueta ??
      estado
    );
  }

  private requestDesde(
    candidatura: Candidatura,
    estado: EstadoCandidatura,
  ): CandidaturaRequest {
    return {
      empresa: candidatura.empresa,
      puesto: candidatura.puesto,
      url: candidatura.url,
      descripcion: candidatura.descripcion,
      estado,
      fechaAplicacion: candidatura.fechaAplicacion,
      notas: candidatura.notas,
    };
  }

  private textoONulo(texto: string): string | null {
    const limpio = texto.trim();
    return limpio ? limpio : null;
  }

  private mensajeError(error: HttpErrorResponse, accion: string): string {
    if (error.status === 0) {
      return 'No se puede conectar con el backend. Comprueba que Spring Boot está en marcha.';
    }

    if (error.status === 401) {
      return 'Tu sesión ha caducado. Cierra sesión y vuelve a entrar.';
    }

    return `No se ha podido ${accion}. Inténtalo de nuevo.`;
  }
}