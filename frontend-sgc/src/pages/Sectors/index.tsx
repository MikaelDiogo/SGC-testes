import { useEffect, useState } from 'react';
import CrudPage, { FormField } from '../../components/CrudPage';
import { buildingsApi, enterprisesApi, sectorsApi } from '../../services/resources';
import type { Sector } from '../../types/entities';

export default function Sectors() {
  const [buildings, setBuildings] = useState<{ value: number; label: string }[]>([]);
  const [enterprises, setEnterprises] = useState<{ value: number; label: string }[]>([]);

  useEffect(() => {
    buildingsApi.list().then((b) => setBuildings(b.map((x) => ({ value: x.id, label: x.name }))));
    enterprisesApi.list().then((e) => setEnterprises(e.map((x) => ({ value: x.id, label: x.name }))));
  }, []);

  return (
    <CrudPage<Sector>
      title="Setores"
      load={sectorsApi.list}
      onCreate={(data) => sectorsApi.create(data as Partial<Sector>)}
      onUpdate={(id, data) => sectorsApi.update(id, data as Partial<Sector>)}
      onDelete={sectorsApi.remove}
      columns={[
        { key: 'name', label: 'Nome' },
        { key: 'buildingName', label: 'Estrutura' },
        { key: 'enterpriseName', label: 'Empresa' },
      ]}
      getInitialForm={(item) => ({
        name: item?.name ?? '',
        description: item?.description ?? '',
        buildingId: item?.buildingId ?? '',
        enterpriseId: item?.enterpriseId ?? '',
      })}
      formFields={(_, ctx) => {
        const { form, setForm } = ctx;
        const onChange = (name: string, value: unknown) => setForm({ ...form, [name]: value });
        return (
          <div className="form-grid">
            <FormField label="Nome" name="name" value={form.name} onChange={onChange} required />
            <FormField label="Estrutura" name="buildingId" value={form.buildingId} onChange={onChange} options={buildings} />
            <FormField label="Empresa" name="enterpriseId" value={form.enterpriseId} onChange={onChange} options={enterprises} />
            <FormField label="Descricao" name="description" value={form.description} onChange={onChange} type="textarea" />
          </div>
        );
      }}
    />
  );
}
