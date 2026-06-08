import { useEffect, useState } from 'react';
import CrudPage, { FormField } from '../../components/CrudPage';
import { buildingsApi, enterprisesApi } from '../../services/resources';
import type { Building } from '../../types/entities';

export default function PhysicalStructure() {
  const [enterprises, setEnterprises] = useState<{ value: number; label: string }[]>([]);
  const [buildings, setBuildings] = useState<{ value: number; label: string }[]>([]);

  useEffect(() => {
    enterprisesApi.list().then((e) => setEnterprises(e.map((x) => ({ value: x.id, label: x.name }))));
    buildingsApi.list().then((b) => setBuildings(b.map((x) => ({ value: x.id, label: x.name }))));
  }, []);

  return (
    <CrudPage<Building>
      title="Estrutura Fisica"
      load={buildingsApi.list}
      onCreate={(data) => buildingsApi.create(data as Partial<Building>)}
      onUpdate={(id, data) => buildingsApi.update(id, data as Partial<Building>)}
      onDelete={buildingsApi.remove}
      columns={[
        { key: 'name', label: 'Nome' },
        { key: 'type', label: 'Tipo' },
        { key: 'parentName', label: 'Pai' },
        { key: 'enterpriseName', label: 'Empresa' },
      ]}
      getInitialForm={(item) => ({
        name: item?.name ?? '',
        type: item?.type ?? '',
        description: item?.description ?? '',
        parentId: item?.parentId ?? '',
        enterpriseId: item?.enterpriseId ?? '',
      })}
      formFields={(_, ctx) => {
        const { form, setForm } = ctx;
        const onChange = (name: string, value: unknown) => setForm({ ...form, [name]: value });
        return (
          <div className="form-grid">
            <FormField label="Nome" name="name" value={form.name} onChange={onChange} required />
            <FormField label="Tipo" name="type" value={form.type} onChange={onChange} />
            <FormField label="Estrutura Pai" name="parentId" value={form.parentId} onChange={onChange} options={buildings} />
            <FormField label="Empresa" name="enterpriseId" value={form.enterpriseId} onChange={onChange} options={enterprises} />
            <FormField label="Descricao" name="description" value={form.description} onChange={onChange} type="textarea" />
          </div>
        );
      }}
    />
  );
}
