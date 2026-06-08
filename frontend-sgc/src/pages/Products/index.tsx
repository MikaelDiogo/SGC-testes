import { useEffect, useState } from 'react';
import CrudPage, { FormField } from '../../components/CrudPage';
import { brandsApi, materialsApi, productsApi } from '../../services/resources';
import type { Product } from '../../types/entities';

export default function Products() {
  const [brands, setBrands] = useState<{ value: number; label: string }[]>([]);
  const [materials, setMaterials] = useState<{ value: number; label: string }[]>([]);

  useEffect(() => {
    brandsApi.list().then((b) => setBrands(b.map((x) => ({ value: x.id, label: x.name }))));
    materialsApi.list().then((m) => setMaterials(m.map((x) => ({ value: x.id, label: x.name }))));
  }, []);

  return (
    <CrudPage<Product>
      title="Produtos"
      load={productsApi.list}
      onCreate={(data) => productsApi.create(data as Partial<Product>)}
      onUpdate={(id, data) => productsApi.update(id, data as Partial<Product>)}
      onDelete={productsApi.remove}
      columns={[
        { key: 'name', label: 'Nome' },
        { key: 'model', label: 'Modelo' },
        { key: 'brandName', label: 'Marca' },
        { key: 'materialName', label: 'Material' },
      ]}
      getInitialForm={(item) => ({
        name: item?.name ?? '',
        model: item?.model ?? '',
        description: item?.description ?? '',
        brandId: item?.brandId ?? '',
        materialId: item?.materialId ?? '',
      })}
      formFields={(_, ctx) => {
        const { form, setForm } = ctx;
        const onChange = (name: string, value: unknown) => setForm({ ...form, [name]: value });
        return (
          <div className="form-grid">
            <FormField label="Nome" name="name" value={form.name} onChange={onChange} required />
            <FormField label="Modelo" name="model" value={form.model} onChange={onChange} />
            <FormField label="Marca" name="brandId" value={form.brandId} onChange={onChange} options={brands} />
            <FormField label="Material" name="materialId" value={form.materialId} onChange={onChange} options={materials} />
            <FormField label="Descricao" name="description" value={form.description} onChange={onChange} type="textarea" />
          </div>
        );
      }}
    />
  );
}
