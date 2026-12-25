export interface Perfil {
  nombre: string;
  email: string;
  perfilProfesional: string | null;
}

export interface PerfilRequest {
  perfilProfesional: string | null;
}