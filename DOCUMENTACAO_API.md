# SGC — Documentação da API e Integração

Sistema de Gerenciamento e Controle de Patrimônio (SGC). Este documento descreve a arquitetura, endpoints REST, modelos de dados, autenticação e como o frontend consome a API.

---

## Índice

1. [Visão geral](#visão-geral)
2. [Arquitetura](#arquitetura)
3. [Como executar](#como-executar)
4. [Autenticação](#autenticação)
5. [Formato de respostas e erros](#formato-de-respostas-e-erros)
6. [Endpoints](#endpoints)
7. [Enums](#enums)
8. [Integração Frontend](#integração-frontend)
9. [Próximos passos (WhatsApp)](#próximos-passos-whatsapp)

---

## Visão geral

O SGC automatiza o controle de patrimônio empresarial, substituindo processos manuais por:

- Cadastro e rastreamento de **ativos patrimoniais**
- **Movimentações** entre setores
- **Ordens de serviço** e manutenção
- **Auditorias** patrimoniais
- **Relatórios** e dashboard gerencial

| Camada | Tecnologia | Pasta |
|--------|------------|-------|
| Backend | Java 17, Spring Boot 3.2, JPA, Spring Security, JWT | `Backend-SGC/` |
| Frontend | React 18, TypeScript, Vite, React Router, Axios | `frontend-sgc/` |
| Banco (dev) | H2 em memória | — |
| Banco (prod) | PostgreSQL via Docker Compose | `compose.yaml` |

**URL base da API:** `http://localhost:8080/api`

**URL do frontend:** `http://localhost:5173`

**Usuário padrão (seed):**

| Campo | Valor |
|-------|-------|
| E-mail | `admin@sgc.com` |
| Senha | `admin123` |
| Perfil | `ADMIN` |

---

## Arquitetura

### Backend (Clean Architecture simplificada)

```
br.edu.fpo.Backend_SGC
├── config/          → CORS, Security, inicialização de dados
├── controller/      → Camada REST (entrada HTTP)
├── dtos/            → Objetos de transferência (request/response)
├── entities/        → Entidades JPA
│   ├── gestao/      → Empresa, usuários, setores, marcas...
│   ├── produtos/    → Produtos e ativos
│   ├── historico/   → Auditorias, OS, movimentações
│   └── shared/      → Telefones, e-mails, logos
├── enums/           → Status e papéis
├── exceptions/      → Tratamento global de erros
├── repositories/    → Acesso a dados (Spring Data JPA)
├── security/        → JWT e filtros
└── services/        → Regras de negócio
```

**Fluxo de uma requisição:**

```
Controller → Service → Repository → Banco de dados
                ↓
              DTO ← Entity (mapeamento)
```

### Frontend

```
src/
├── components/      → Layout, CrudPage reutilizável
├── context/         → AuthContext (sessão JWT)
├── hooks/           → useAuth
├── pages/           → Telas por domínio
├── routes/          → Rotas públicas e protegidas
├── services/        → api.ts (Axios) + resources.ts
└── types/           → Tipagens TypeScript
```

---

## Como executar

### Backend

```bash
cd Backend-SGC
# Requer Java 17+ e Maven
mvn spring-boot:run
```

O backend sobe na porta **8080** com H2 em memória. Console H2: `http://localhost:8080/h2-console`

### PostgreSQL (opcional)

```bash
cd Backend-SGC
docker compose up -d
```

Configure `application-prod.properties` ou variáveis de ambiente para apontar ao PostgreSQL.

### Frontend

```bash
cd frontend-sgc
npm install
npm run dev
```

O Vite faz proxy de `/api` para `http://localhost:8080` em desenvolvimento.

---

## Autenticação

Todas as rotas (exceto login) exigem header:

```
Authorization: Bearer <token_jwt>
```

### POST `/api/auth/login`

Autentica o usuário e retorna token JWT.

**Request body:**

```json
{
  "email": "admin@sgc.com",
  "password": "admin123"
}
```

**Response `200 OK`:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "user": {
    "id": 1,
    "name": "Administrador",
    "email": "admin@sgc.com",
    "role": "ADMIN",
    "sectorId": null,
    "sectorName": null,
    "phone": null,
    "active": true
  }
}
```

**Erros:** `400` credenciais inválidas.

**Expiração do token:** 24 horas (configurável em `sgc.jwt.expiration-ms`).

---

## Formato de respostas e erros

### Erro padrão

```json
{
  "timestamp": "2026-06-08T16:30:00",
  "status": 404,
  "message": "Usuario nao encontrado: 99"
}
```

### Erro de validação (`400`)

```json
{
  "timestamp": "2026-06-08T16:30:00",
  "status": 400,
  "message": "Erro de validacao",
  "errors": {
    "email": "must be a well-formed email address"
  }
}
```

### Códigos HTTP utilizados

| Código | Uso |
|--------|-----|
| `200` | Sucesso (GET, PUT, PATCH) |
| `201` | Criado (POST) |
| `204` | Excluído sem corpo (DELETE) |
| `400` | Regra de negócio / validação |
| `401` | Não autenticado |
| `404` | Recurso não encontrado |
| `500` | Erro interno |

---

## Endpoints

Padrão CRUD comum (quando aplicável):

| Método | Rota | Descrição |
|--------|------|-----------|
| `GET` | `/recurso` | Lista todos |
| `GET` | `/recurso/{id}` | Busca por ID |
| `POST` | `/recurso` | Cria |
| `PUT` | `/recurso/{id}` | Atualiza completo |
| `DELETE` | `/recurso/{id}` | Remove |

---

### Usuários — `/api/users`

Gerencia funcionários do sistema.

#### GET `/api/users`

Lista todos os usuários.

**Response:** array de `GetUserDTO`

#### GET `/api/users/{id}`

Busca usuário por ID.

#### POST `/api/users`

Cria usuário.

**Request (`PostUserDTO`):**

```json
{
  "name": "João Silva",
  "email": "joao@empresa.com",
  "password": "senha123",
  "role": "TECNICO",
  "sectorId": 1,
  "phone": "51999999999",
  "active": true
}
```

| Campo | Tipo | Obrigatório | Descrição |
|-------|------|-------------|-----------|
| name | string | sim | Nome completo |
| email | string | sim | E-mail único |
| password | string | sim | Senha (armazenada com BCrypt) |
| role | RoleUser | sim | Perfil de acesso |
| sectorId | long | não | Setor vinculado |
| phone | string | não | Telefone |
| active | boolean | não | Padrão: `true` |

#### PUT `/api/users/{id}`

Atualização completa (`PutUserDTO`). Mesmos campos do POST; `password` é opcional (mantém a atual se omitido).

#### PATCH `/api/users/{id}`

Atualização parcial (`PatchUserDTO`). Apenas campos enviados são alterados.

#### DELETE `/api/users/{id}`

Remove o usuário.

---

### Empresas — `/api/enterprises`

Cadastro da empresa e contatos.

#### POST `/api/enterprises`

```json
{
  "name": "Empresa Exemplo LTDA",
  "cnpj": "12.345.678/0001-99",
  "address": "Rua Principal, 100",
  "phones": [{ "value": "5133334444", "type": "COMERCIAL" }],
  "emails": [{ "value": "contato@empresa.com", "type": "PRINCIPAL" }],
  "logos": ["https://exemplo.com/logo.png"]
}
```

**Response (`EnterpriseDTO`):** inclui `id`, listas de telefones, e-mails e URLs de logo.

---

### Marcas — `/api/brands`

#### POST `/api/brands`

```json
{
  "name": "Dell",
  "description": "Fabricante de equipamentos de TI"
}
```

---

### Materiais — `/api/materials`

Tipos de material para classificação de produtos.

#### POST `/api/materials`

```json
{
  "name": "Plástico",
  "description": "Componentes em plástico",
  "unit": "UN"
}
```

---

### Estrutura física — `/api/buildings`

Prédios, andares, salas (hierarquia via `parentId`).

#### POST `/api/buildings`

```json
{
  "name": "Sede Principal",
  "type": "PREDIO",
  "description": "Edifício administrativo",
  "parentId": null,
  "enterpriseId": 1
}
```

| type sugerido | Descrição |
|---------------|-----------|
| PREDIO | Edifício |
| ANDAR | Andar |
| SALA | Sala / ambiente |

---

### Setores — `/api/sectors`

Departamentos / áreas da empresa.

#### POST `/api/sectors`

```json
{
  "name": "TI",
  "description": "Tecnologia da Informação",
  "buildingId": 1,
  "enterpriseId": 1
}
```

---

### Produtos — `/api/products`

Catálogo de produtos (modelo base para patrimônio).

#### POST `/api/products`

```json
{
  "name": "Notebook",
  "model": "Latitude 5420",
  "description": "Notebook corporativo",
  "brandId": 1,
  "materialId": 1
}
```

---

### Patrimônio (Ativos) — `/api/assets`

Itens patrimoniais rastreáveis com etiqueta única.

#### POST `/api/assets`

```json
{
  "patrimonyTag": "PAT-2026-0001",
  "productId": 1,
  "sectorId": 1,
  "buildingId": 1,
  "status": "ATIVO",
  "acquisitionDate": "2024-03-15",
  "acquisitionValue": 4500.00,
  "responsibleId": 2,
  "notes": "Entregue ao colaborador em 15/03/2024"
}
```

| Campo | Tipo | Obrigatório | Descrição |
|-------|------|-------------|-----------|
| patrimonyTag | string | sim | Etiqueta patrimonial única |
| productId | long | não | Produto vinculado |
| sectorId | long | não | Setor atual |
| buildingId | long | não | Localização física |
| status | AssetStatus | não | Padrão: `ATIVO` |
| acquisitionDate | date | não | Data de aquisição |
| acquisitionValue | decimal | não | Valor de aquisição |
| responsibleId | long | não | Responsável pelo ativo |
| notes | string | não | Observações |

**Regra de negócio:** `patrimonyTag` deve ser única no sistema.

---

### Movimentações — `/api/movements`

Registra transferência de ativo entre setores e atualiza o setor do ativo automaticamente.

#### GET `/api/movements`

Lista todas as movimentações.

#### GET `/api/movements/asset/{assetId}`

Histórico de movimentações de um ativo específico.

#### POST `/api/movements`

```json
{
  "assetId": 1,
  "toSectorId": 2,
  "movedById": 1,
  "reason": "Transferência por mudança de departamento"
}
```

| Campo | Tipo | Obrigatório |
|-------|------|-------------|
| assetId | long | sim |
| toSectorId | long | sim |
| movedById | long | não |
| reason | string | não |

**Comportamento:** cria registro em `movements`, define `fromSector` com o setor anterior do ativo e atualiza `sector` do ativo para `toSectorId`.

---

### Ordens de serviço — `/api/service-orders`

Chamados de manutenção vinculados a ativos.

#### POST `/api/service-orders`

```json
{
  "title": "Troca de HD",
  "description": "HD com setores defeituosos",
  "status": "ABERTO",
  "assetId": 1,
  "reporterId": 3,
  "assigneeId": 2,
  "maintenanceNotes": "Aguardando peça"
}
```

**Regra:** ao alterar status para `CONCLUIDO` ou `CANCELADO`, o campo `closedAt` é preenchido automaticamente.

---

### Auditorias — `/api/audits`

Controle de auditorias patrimoniais.

#### POST `/api/audits`

```json
{
  "title": "Auditoria anual - TI",
  "auditDate": "2026-06-01T09:00:00",
  "auditorId": 1,
  "sectorId": 1,
  "status": "PENDENTE",
  "notes": "Verificar todos os notebooks",
  "findings": null
}
```

---

### Relatórios — `/api/reports`

#### GET `/api/reports/dashboard`

Retorna indicadores consolidados para o dashboard.

**Response (`DashboardReportDTO`):**

```json
{
  "totalAssets": 150,
  "activeAssets": 140,
  "maintenanceAssets": 5,
  "decommissionedAssets": 5,
  "openServiceOrders": 3,
  "pendingAudits": 2,
  "totalEmployees": 25,
  "totalSectors": 8,
  "assetsBySector": {
    "TI": 45,
    "RH": 12
  },
  "serviceOrdersByStatus": {
    "ABERTO": 2,
    "EM_ATENDIMENTO": 1
  }
}
```

---

## Enums

### RoleUser (perfil de usuário)

| Valor | Descrição |
|-------|-----------|
| `ADMIN` | Acesso total |
| `GESTOR` | Gestão e relatórios |
| `TECNICO` | Manutenção e OS |
| `COLABORADOR` | Consulta e solicitações |

### AssetStatus (status do patrimônio)

| Valor | Descrição |
|-------|-----------|
| `ATIVO` | Em uso normal |
| `MANUTENCAO` | Em manutenção |
| `BAIXADO` | Baixado do patrimônio |
| `EMPRESTADO` | Emprestado temporariamente |

### StatusCalled (ordem de serviço)

| Valor | Descrição |
|-------|-----------|
| `ABERTO` | Aberta |
| `EM_ATENDIMENTO` | Em atendimento |
| `AGUARDANDO_PECA` | Aguardando peça |
| `CONCLUIDO` | Concluída |
| `CANCELADO` | Cancelada |

### AuditStatus (auditoria)

| Valor | Descrição |
|-------|-----------|
| `PENDENTE` | Pendente |
| `EM_ANDAMENTO` | Em andamento |
| `CONCLUIDA` | Concluída |
| `CANCELADA` | Cancelada |

---

## Integração Frontend

### Configuração da API

Arquivo: `frontend-sgc/src/services/api.ts`

- Base URL: `VITE_API_URL` ou `http://localhost:8080/api`
- Token JWT armazenado em `localStorage` (`sgc_token`)
- Interceptor adiciona `Authorization: Bearer` em todas as requisições
- Resposta `401` redireciona para `/login`

### Mapeamento de telas → endpoints

| Tela (rota) | Serviço | Endpoints |
|-------------|---------|-----------|
| Login (`/login`) | `authApi` | `POST /auth/login` |
| Dashboard (`/`) | `reportsApi` | `GET /reports/dashboard` |
| Empresa (`/empresa`) | `enterprisesApi` | CRUD `/enterprises` |
| Funcionários (`/funcionarios`) | `usersApi` | CRUD `/users` |
| Marcas (`/marcas`) | `brandsApi` | CRUD `/brands` |
| Materiais (`/materiais`) | `materialsApi` | CRUD `/materials` |
| Estrutura física (`/estrutura-fisica`) | `buildingsApi` | CRUD `/buildings` |
| Setores (`/setores`) | `sectorsApi` | CRUD `/sectors` |
| Produtos (`/produtos`) | `productsApi` | CRUD `/products` |
| Patrimônio (`/patrimonio`) | `assetsApi` | CRUD `/assets` |
| Movimentações (`/movimentacoes`) | `movementsApi` | `GET/POST /movements` |
| Ordens de serviço (`/ordens-servico`) | `serviceOrdersApi` | CRUD `/service-orders` |
| Relatórios (`/relatorios`) | `reportsApi`, `auditsApi` | Dashboard + listagem de auditorias |

### Componente reutilizável

`CrudPage` centraliza listagem, modal de formulário, create/update/delete para a maioria das telas cadastrais.

### Autenticação no frontend

- `AuthProvider` envolve a aplicação
- `ProtectedRoute` bloqueia rotas sem token
- `useAuth()` expõe `user`, `login`, `logout`, `isAuthenticated`

---

## Próximos passos (WhatsApp)

A integração com WhatsApp ainda não está implementada. Arquitetura sugerida:

1. **Webhook** no backend (`/api/webhooks/whatsapp`) para receber mensagens
2. **Service** de notificações para:
   - Abertura/atualização de OS
   - Alertas de auditoria
   - Confirmação de movimentação
3. **Templates** de mensagem por tipo de evento
4. Opções de provedor: Twilio, Meta Cloud API, Evolution API

O sistema web já cobre CRUD completo; o WhatsApp pode operar como canal complementar de consulta e abertura de chamados via bot.

---

## Modelo de dados (relacionamentos)

```
Enterprise ──┬── Building ── Sector
             └── (contatos: Phone, Email, Logo)

Brand ── Product ── Ativo ──┬── Sector
Material ──┘                ├── Building
                            └── User (responsável)

Ativo ── Called (OS)
Ativo ── Movement

Sector ── Audit
User ── Audit (auditor)
```

---

## Variáveis de ambiente

### Backend (`application.properties`)

| Propriedade | Descrição | Padrão |
|-------------|-----------|--------|
| `server.port` | Porta HTTP | `8080` |
| `sgc.jwt.secret` | Chave JWT | (alterar em produção) |
| `sgc.jwt.expiration-ms` | Expiração token (ms) | `86400000` |
| `sgc.cors.allowed-origins` | Origens CORS | `localhost:5173` |

### Frontend

| Variável | Descrição |
|----------|-----------|
| `VITE_API_URL` | URL base da API (ex: `http://localhost:8080/api`) |

---

## Resumo de arquivos principais

### Backend

| Arquivo | Função |
|---------|--------|
| `BackendSgcApplication.java` | Entry point Spring Boot |
| `SecurityConfig.java` | JWT + CORS + rotas públicas |
| `DataInitializer.java` | Usuário admin inicial |
| `*Controller.java` | Endpoints REST |
| `*Service.java` | Regras de negócio |

### Frontend

| Arquivo | Função |
|---------|--------|
| `main.tsx` | Bootstrap React |
| `routes/index.tsx` | Definição de rotas |
| `services/resources.ts` | Chamadas HTTP por domínio |
| `components/CrudPage.tsx` | CRUD genérico |
| `components/Layout/index.tsx` | Menu lateral e shell |

---

*Documentação gerada para o projeto SGC — FPO.*
