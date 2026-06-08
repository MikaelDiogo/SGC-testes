export type AssetStatus = 'ATIVO' | 'MANUTENCAO' | 'BAIXADO' | 'EMPRESTADO';
export type StatusCalled = 'ABERTO' | 'EM_ATENDIMENTO' | 'AGUARDANDO_PECA' | 'CONCLUIDO' | 'CANCELADO';
export type AuditStatus = 'PENDENTE' | 'EM_ANDAMENTO' | 'CONCLUIDA' | 'CANCELADA';

export interface Enterprise {
  id: number;
  name: string;
  cnpj?: string;
  address?: string;
  phones?: { id?: number; value: string; type?: string }[];
  emails?: { id?: number; value: string; type?: string }[];
  logos?: string[];
}

export interface Brand {
  id: number;
  name: string;
  description?: string;
}

export interface Material {
  id: number;
  name: string;
  description?: string;
  unit?: string;
}

export interface Building {
  id: number;
  name: string;
  type?: string;
  description?: string;
  parentId?: number;
  parentName?: string;
  enterpriseId?: number;
  enterpriseName?: string;
}

export interface Sector {
  id: number;
  name: string;
  description?: string;
  buildingId?: number;
  buildingName?: string;
  enterpriseId?: number;
  enterpriseName?: string;
}

export interface Product {
  id: number;
  name: string;
  model?: string;
  description?: string;
  brandId?: number;
  brandName?: string;
  materialId?: number;
  materialName?: string;
}

export interface Asset {
  id: number;
  patrimonyTag: string;
  productId?: number;
  productName?: string;
  sectorId?: number;
  sectorName?: string;
  buildingId?: number;
  buildingName?: string;
  status: AssetStatus;
  acquisitionDate?: string;
  acquisitionValue?: number;
  responsibleId?: number;
  responsibleName?: string;
  notes?: string;
}

export interface Audit {
  id: number;
  title: string;
  auditDate: string;
  auditorId?: number;
  auditorName?: string;
  sectorId?: number;
  sectorName?: string;
  status: AuditStatus;
  notes?: string;
  findings?: string;
}

export interface ServiceOrder {
  id: number;
  title: string;
  description?: string;
  status: StatusCalled;
  assetId?: number;
  assetTag?: string;
  reporterId?: number;
  reporterName?: string;
  assigneeId?: number;
  assigneeName?: string;
  createdAt: string;
  closedAt?: string;
  maintenanceNotes?: string;
}

export interface Movement {
  id: number;
  assetId: number;
  assetTag?: string;
  fromSectorId?: number;
  fromSectorName?: string;
  toSectorId: number;
  toSectorName?: string;
  movedById?: number;
  movedByName?: string;
  movementDate: string;
  reason?: string;
}

export interface DashboardReport {
  totalAssets: number;
  activeAssets: number;
  maintenanceAssets: number;
  decommissionedAssets: number;
  openServiceOrders: number;
  pendingAudits: number;
  totalEmployees: number;
  totalSectors: number;
  assetsBySector: Record<string, number>;
  serviceOrdersByStatus: Record<string, number>;
}
