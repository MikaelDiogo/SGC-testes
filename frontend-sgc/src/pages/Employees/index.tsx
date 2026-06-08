import { useEffect, useState } from 'react';
import CrudPage, { FormField } from '../../components/CrudPage';
import { sectorsApi, usersApi } from '../../services/resources';
import type { User, RoleUser } from '../../types/auth';

export default function Employees() {
  const [sectors, setSectors] = useState<{ value: number; label: string }[]>([]);

  useEffect(() => {
    sectorsApi.list().then((s) => setSectors(s.map((x) => ({ value: x.id, label: x.name }))));
  }, []);

  return (
    <CrudPage<User>
      title="Funcionarios"
      load={usersApi.list}
      onCreate={(data) =>
        usersApi.create({
          name: String(data.name),
          email: String(data.email),
          password: String(data.password),
          role: data.role as RoleUser,
          sectorId: data.sectorId ? Number(data.sectorId) : undefined,
          phone: data.phone ? String(data.phone) : undefined,
          active: data.active !== false,
        })
      }
      onUpdate={(id, data) =>
        usersApi.update(id, {
          name: String(data.name),
          email: String(data.email),
          password: data.password ? String(data.password) : undefined,
          role: data.role as RoleUser,
          sectorId: data.sectorId ? Number(data.sectorId) : undefined,
          phone: data.phone ? String(data.phone) : undefined,
          active: data.active !== false,
        })
      }
      onDelete={usersApi.remove}
      columns={[
        { key: 'name', label: 'Nome' },
        { key: 'email', label: 'E-mail' },
        { key: 'role', label: 'Perfil' },
        { key: 'sectorName', label: 'Setor' },
        {
          key: 'active',
          label: 'Status',
          render: (u) => (
            <span className={`badge ${u.active ? 'badge-success' : 'badge-danger'}`}>
              {u.active ? 'Ativo' : 'Inativo'}
            </span>
          ),
        },
      ]}
      getInitialForm={(item) => ({
        name: item?.name ?? '',
        email: item?.email ?? '',
        password: '',
        role: item?.role ?? 'COLABORADOR',
        sectorId: item?.sectorId ?? '',
        phone: item?.phone ?? '',
        active: item?.active ?? true,
      })}
      formFields={(editing, ctx) => {
        const { form, setForm } = ctx;
        const onChange = (name: string, value: unknown) => setForm({ ...form, [name]: value });
        return (
          <div className="form-grid">
            <FormField label="Nome" name="name" value={form.name} onChange={onChange} required />
            <FormField label="E-mail" name="email" value={form.email} onChange={onChange} required />
            <FormField
              label={editing ? 'Nova Senha (opcional)' : 'Senha'}
              name="password"
              value={form.password}
              onChange={onChange}
              type="password"
              required={!editing}
            />
            <FormField
              label="Perfil"
              name="role"
              value={form.role}
              onChange={onChange}
              options={[
                { value: 'ADMIN', label: 'Admin' },
                { value: 'GESTOR', label: 'Gestor' },
                { value: 'TECNICO', label: 'Tecnico' },
                { value: 'COLABORADOR', label: 'Colaborador' },
              ]}
            />
            <FormField label="Setor" name="sectorId" value={form.sectorId} onChange={onChange} options={sectors} />
            <FormField label="Telefone" name="phone" value={form.phone} onChange={onChange} />
          </div>
        );
      }}
    />
  );
}
