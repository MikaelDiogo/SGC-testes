import { api } from './api';
import type {
  Asset,
  Audit,
  Brand,
  Building,
  DashboardReport,
  Enterprise,
  Material,
  Movement,
  Product,
  Sector,
  ServiceOrder,
} from '../types/entities';
import type { LoginResponse, User } from '../types/auth';
import type { RoleUser } from '../types/auth';

export const authApi = {
  login: (email: string, password: string) =>
    api.post<LoginResponse>('/auth/login', { email, password }).then((r) => r.data),
};

export const usersApi = {
  list: () => api.get<User[]>('/users').then((r) => r.data),
  get: (id: number) => api.get<User>(`/users/${id}`).then((r) => r.data),
  create: (data: {
    name: string;
    email: string;
    password: string;
    role: RoleUser;
    sectorId?: number;
    phone?: string;
    active?: boolean;
  }) => api.post<User>('/users', data).then((r) => r.data),
  update: (id: number, data: Partial<User> & { password?: string }) =>
    api.put<User>(`/users/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/users/${id}`),
};

export const enterprisesApi = {
  list: () => api.get<Enterprise[]>('/enterprises').then((r) => r.data),
  create: (data: Partial<Enterprise>) => api.post<Enterprise>('/enterprises', data).then((r) => r.data),
  update: (id: number, data: Partial<Enterprise>) =>
    api.put<Enterprise>(`/enterprises/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/enterprises/${id}`),
};

export const brandsApi = {
  list: () => api.get<Brand[]>('/brands').then((r) => r.data),
  create: (data: Partial<Brand>) => api.post<Brand>('/brands', data).then((r) => r.data),
  update: (id: number, data: Partial<Brand>) => api.put<Brand>(`/brands/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/brands/${id}`),
};

export const materialsApi = {
  list: () => api.get<Material[]>('/materials').then((r) => r.data),
  create: (data: Partial<Material>) => api.post<Material>('/materials', data).then((r) => r.data),
  update: (id: number, data: Partial<Material>) =>
    api.put<Material>(`/materials/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/materials/${id}`),
};

export const buildingsApi = {
  list: () => api.get<Building[]>('/buildings').then((r) => r.data),
  create: (data: Partial<Building>) => api.post<Building>('/buildings', data).then((r) => r.data),
  update: (id: number, data: Partial<Building>) =>
    api.put<Building>(`/buildings/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/buildings/${id}`),
};

export const sectorsApi = {
  list: () => api.get<Sector[]>('/sectors').then((r) => r.data),
  create: (data: Partial<Sector>) => api.post<Sector>('/sectors', data).then((r) => r.data),
  update: (id: number, data: Partial<Sector>) => api.put<Sector>(`/sectors/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/sectors/${id}`),
};

export const productsApi = {
  list: () => api.get<Product[]>('/products').then((r) => r.data),
  create: (data: Partial<Product>) => api.post<Product>('/products', data).then((r) => r.data),
  update: (id: number, data: Partial<Product>) => api.put<Product>(`/products/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/products/${id}`),
};

export const assetsApi = {
  list: () => api.get<Asset[]>('/assets').then((r) => r.data),
  create: (data: Partial<Asset>) => api.post<Asset>('/assets', data).then((r) => r.data),
  update: (id: number, data: Partial<Asset>) => api.put<Asset>(`/assets/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/assets/${id}`),
};

export const auditsApi = {
  list: () => api.get<Audit[]>('/audits').then((r) => r.data),
  create: (data: Partial<Audit>) => api.post<Audit>('/audits', data).then((r) => r.data),
  update: (id: number, data: Partial<Audit>) => api.put<Audit>(`/audits/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/audits/${id}`),
};

export const serviceOrdersApi = {
  list: () => api.get<ServiceOrder[]>('/service-orders').then((r) => r.data),
  create: (data: Partial<ServiceOrder>) => api.post<ServiceOrder>('/service-orders', data).then((r) => r.data),
  update: (id: number, data: Partial<ServiceOrder>) =>
    api.put<ServiceOrder>(`/service-orders/${id}`, data).then((r) => r.data),
  remove: (id: number) => api.delete(`/service-orders/${id}`),
};

export const movementsApi = {
  list: () => api.get<Movement[]>('/movements').then((r) => r.data),
  create: (data: { assetId: number; toSectorId: number; movedById?: number; reason?: string }) =>
    api.post<Movement>('/movements', data).then((r) => r.data),
};

export const reportsApi = {
  dashboard: () => api.get<DashboardReport>('/reports/dashboard').then((r) => r.data),
};
