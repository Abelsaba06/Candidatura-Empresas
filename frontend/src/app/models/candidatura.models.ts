export type EstadoCandidatura =
  | 'GUARDADA'
  | 'APLICADA'
  | 'ENTREVISTA'
  | 'PRUEBA_TECNICA'
  | 'RECHAZADA'
  | 'OFERTA';

export const ESTADOS_CANDIDATURA: ReadonlyArray<{
  valor: EstadoCandidatura;
  etiqueta: string;
}> = [
  { valor: 'GUARDADA', etiqueta: 'Guardada' },
  { valor: 'APLICADA', etiqueta: 'Aplicada' },
  { valor: 'ENTREVISTA', etiqueta: 'Entrevista' },
  { valor: 'PRUEBA_TECNICA', etiqueta: 'Prueba técnica' },
  { valor: 'RECHAZADA', etiqueta: 'Rechazada' },
  { valor: 'OFERTA', etiqueta: 'Oferta' },
];

export interface Candidatura {
  id: number;
  empresa: string;
  puesto: string;
  url: string | null;
  descripcion: string | null;
  estado: EstadoCandidatura;
  fechaAplicacion: string | null;
  notas: string | null;
  creadaEn: string;
  actualizadaEn: string;
}

export interface CandidaturaRequest {
  empresa: string;
  puesto: string;
  url: string | null;
  descripcion: string | null;
  estado: EstadoCandidatura;
  fechaAplicacion: string | null;
  notas: string | null;
}