import { useEffect, useState } from 'react';
import CrudPage, { FormField } from '../../components/CrudPage';
import { assetsApi, serviceOrdersApi, usersApi } from '../../services/resources';
import type { ServiceOrder } from '../../types/entities';

export default function ServiceOrders() {
  const [assets, setAssets] = useState<{ value: number; label: string }[]>([]);
  const [users, setUsers] = useState<{ value: number; label: string }[]>([]);

  useEffect(() => {
    assetsApi.list().then((a) => setAssets(a.map((x) => ({ value: x.id, label: x.patrimonyTag }))));
    usersApi.list().then((u) => setUsers(u.map((x) => ({ value: x.id, label: x.name }))));
  }, []);

  return (
    <CrudPage<ServiceOrder>
      title="Ordens de Servico"
      load={serviceOrdersApi.list}
      onCreate={(data) => serviceOrdersApi.create(data as Partial<ServiceOrder>)}
      onUpdate={(id, data) => serviceOrdersApi.update(id, data as Partial<ServiceOrder>)}
      onDelete={serviceOrdersApi.remove}
      columns={[
        { key: 'title', label: 'Titulo' },
        { key: 'assetTag', label: 'Ativo' },
        {
          key: 'status',
          label: 'Status',
          render: (o) => <span className="badge badge-warning">{o.status.replace(/_/g, ' ')}</span>,
        },
        { key: 'assigneeName', label: 'Responsavel' },
        {
          key: 'createdAt',
          label: 'Abertura',
          render: (o) => new Date(o.createdAt).toLocaleDateString('pt-BR'),
        },
      ]}
      getInitialForm={(item) => ({
        title: item?.title ?? '',
        description: item?.description ?? '',
        status: item?.status ?? 'ABERTO',
        assetId: item?.assetId ?? '',
        reporterId: item?.reporterId ?? '',
        assigneeId: item?.assigneeId ?? '',
        maintenanceNotes: item?.maintenanceNotes ?? '',
      })}
      formFields={(_, ctx) => {
        const { form, setForm } = ctx;
        const onChange = (name: string, value: unknown) => setForm({ ...form, [name]: value });
        return (
          <div className="form-grid">
            <FormField label="Titulo" name="title" value={form.title} onChange={onChange} required />
            <FormField label="Ativo" name="assetId" value={form.assetId} onChange={onChange} options={assets} />
            <FormField label="Solicitante" name="reporterId" value={form.reporterId} onChange={onChange} options={users} />
            <FormField label="Responsavel" name="assigneeId" value={form.assigneeId} onChange={onChange} options={users} />
            <FormField
              label="Status"
              name="status"
              value={form.status}
              onChange={onChange}
              options={[
                { value: 'ABERTO', label: 'Aberto' },
                { value: 'EM_ATENDIMENTO', label: 'Em Atendimento' },
                { value: 'AGUARDANDO_PECA', label: 'Aguardando Peca' },
                { value: 'CONCLUIDO', label: 'Concluido' },
                { value: 'CANCELADO', label: 'Cancelado' },
              ]}
            />
            <FormField label="Descricao" name="description" value={form.description} onChange={onChange} type="textarea" />
            <FormField label="Notas de Manutencao" name="maintenanceNotes" value={form.maintenanceNotes} onChange={onChange} type="textarea" />
          </div>
        );
      }}
    />
  );
}
