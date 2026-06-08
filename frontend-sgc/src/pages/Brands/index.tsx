import CrudPage, { FormField } from '../../components/CrudPage';
import { brandsApi } from '../../services/resources';
import type { Brand } from '../../types/entities';

export default function Brands() {
  return (
    <CrudPage<Brand>
      title="Marcas"
      load={brandsApi.list}
      onCreate={(data) => brandsApi.create(data as Partial<Brand>)}
      onUpdate={(id, data) => brandsApi.update(id, data as Partial<Brand>)}
      onDelete={brandsApi.remove}
      columns={[
        { key: 'name', label: 'Nome' },
        { key: 'description', label: 'Descricao' },
      ]}
      getInitialForm={(item) => ({ name: item?.name ?? '', description: item?.description ?? '' })}
      formFields={(_, ctx) => {
        const { form, setForm } = ctx;
        const onChange = (name: string, value: unknown) => setForm({ ...form, [name]: value });
        return (
          <div className="form-grid">
            <FormField label="Nome" name="name" value={form.name} onChange={onChange} required />
            <FormField label="Descricao" name="description" value={form.description} onChange={onChange} type="textarea" />
          </div>
        );
      }}
    />
  );
}
