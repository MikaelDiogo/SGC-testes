import CrudPage, { FormField } from '../../components/CrudPage';
import { materialsApi } from '../../services/resources';
import type { Material } from '../../types/entities';

export default function Materials() {
  return (
    <CrudPage<Material>
      title="Materiais"
      load={materialsApi.list}
      onCreate={(data) => materialsApi.create(data as Partial<Material>)}
      onUpdate={(id, data) => materialsApi.update(id, data as Partial<Material>)}
      onDelete={materialsApi.remove}
      columns={[
        { key: 'name', label: 'Nome' },
        { key: 'unit', label: 'Unidade' },
        { key: 'description', label: 'Descricao' },
      ]}
      getInitialForm={(item) => ({
        name: item?.name ?? '',
        unit: item?.unit ?? '',
        description: item?.description ?? '',
      })}
      formFields={(_, ctx) => {
        const { form, setForm } = ctx;
        const onChange = (name: string, value: unknown) => setForm({ ...form, [name]: value });
        return (
          <div className="form-grid">
            <FormField label="Nome" name="name" value={form.name} onChange={onChange} required />
            <FormField label="Unidade" name="unit" value={form.unit} onChange={onChange} />
            <FormField label="Descricao" name="description" value={form.description} onChange={onChange} type="textarea" />
          </div>
        );
      }}
    />
  );
}
