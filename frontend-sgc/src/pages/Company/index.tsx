import CrudPage, { FormField } from '../../components/CrudPage';
import { enterprisesApi } from '../../services/resources';
import type { Enterprise } from '../../types/entities';

export default function Company() {
  return (
    <CrudPage<Enterprise>
      title="Empresa"
      load={enterprisesApi.list}
      onCreate={(data) => enterprisesApi.create(data as Partial<Enterprise>)}
      onUpdate={(id, data) => enterprisesApi.update(id, data as Partial<Enterprise>)}
      onDelete={enterprisesApi.remove}
      columns={[
        { key: 'name', label: 'Nome' },
        { key: 'cnpj', label: 'CNPJ' },
        { key: 'address', label: 'Endereco' },
      ]}
      getInitialForm={(item) => ({
        name: item?.name ?? '',
        cnpj: item?.cnpj ?? '',
        address: item?.address ?? '',
      })}
      formFields={(_, ctx) => {
        const { form, setForm } = ctx;
        const onChange = (name: string, value: unknown) => setForm({ ...form, [name]: value });
        return (
          <div className="form-grid">
            <FormField label="Nome" name="name" value={form.name} onChange={onChange} required />
            <FormField label="CNPJ" name="cnpj" value={form.cnpj} onChange={onChange} />
            <FormField label="Endereco" name="address" value={form.address} onChange={onChange} type="textarea" />
          </div>
        );
      }}
    />
  );
}
