export type RoleUser = 'ADMIN' | 'GESTOR' | 'TECNICO' | 'COLABORADOR';

export interface User {
  id: number;
  name: string;
  email: string;
  role: RoleUser;
  sectorId?: number;
  sectorName?: string;
  phone?: string;
  active: boolean;
}

export interface LoginResponse {
  token: string;
  user: User;
}
