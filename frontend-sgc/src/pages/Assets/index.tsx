import { useEffect, useState } from 'react';
import CrudPage, { FormField } from '../../components/CrudPage';
import { assetsApi, buildingsApi, productsApi, sectorsApi, usersApi } from '../../services/resources';
import type { Asset } from '../../types/entities';

export default function Assets() {
  const [products, setProducts] = useState<{ value: number; label: string }[]>([]);
  const [sectors, setSectors] = useState<{ value: number; label: string }[]>([]);
  const [buildings, setBuildings] = useState<{ value: number; label: string }[]>([]);
  const [users, setUsers] = useState<{ value: number; label: string }[]>([]);

  useEffect(() => {
    productsApi.list().then((p) => setProducts(p.map((x) => ({ value: x.id, label: x.name }))));
    sectorsApi.list().then((s) => setSectors(s.map((x) => ({ value: x.id, label: x.name }))));
    buildingsApi.list().then((b) => setBuildings(b.map((x) => ({ value: x.id, label: x.name }))));
    usersApi.list().then((u) => setUsers(u.map((x) => ({ value: x.id, label: x.name }))));
  }, []);

  return (
    <CrudPage<Asset>
      title="Patrimonio"
      load={assetsApi.list}
      onCreate={(data) => assetsApi.create(data as Partial<Asset>)}
      onUpdate={(id, data) => assetsApi.update(id, data as Partial<Asset>)}
      onDelete={assetsApi.remove}
      columns={[
        { key: 'patrimonyTag', label: 'Etiqueta' },
        { key: 'productName', label: 'Produto' },
        { key: 'sectorName', label: 'Setor' },
        {
          key: 'status',
          label: 'Status',
          render: (a) => <span className="badge badge-info">{a.status}</span>,
        },
        { key: 'responsibleName', label: 'Responsavel' },
      ]}
      getInitialForm={(item) => ({
        patrimonyTag: item?.patrimonyTag ?? '',
        productId: item?.productId ?? '',
        sectorId: item?.sectorId ?? '',
        buildingId: item?.buildingId ?? '',
        status: item?.status ?? 'ATIVO',
        acquisitionDate: item?.acquisitionDate ?? '',
        acquisitionValue: item?.acquisitionValue ?? '',
        responsibleId: item?.responsibleId ?? '',
        notes: item?.notes ?? '',
      })}
      formFields={(_, ctx) => {
        const { form, setForm } = ctx;
        const onChange = (name: string, value: unknown) => setForm({ ...form, [name]: value });
        return (
          <div className="form-grid">
            <FormField label="Etiqueta Patrimonial" name="patrimonyTag" value={form.patrimonyTag} onChange={onChange} required />
            <FormField label="Produto" name="productId" value={form.productId} onChange={onChange} options={products} />
            <FormField label="Setor" name="sectorId" value={form.sectorId} onChange={onChange} options={sectors} />
            <FormField label="Estrutura" name="buildingId" value={form.buildingId} onChange={onChange} options={buildings} />
            <FormField
              label="Status"
              name="status"
              value={form.status}
              onChange={onChange}
              options={[
                { value: 'ATIVO', label: 'Ativo' },
                { value: 'MANUTENCAO', label: 'Manutencao' },
                { value: 'BAIXADO', label: 'Baixado' },
                { value: 'EMPRESTADO', label: 'Emprestado' },
              ]}
            />
            <FormField label="Data Aquisicao" name="acquisitionDate" value={form.acquisitionDate} onChange={onChange} type="date" />
            <FormField label="Valor" name="acquisitionValue" value={form.acquisitionValue} onChange={onChange} type="number" />
            <FormField label="Responsavel" name="responsibleId" value={form.responsibleId} onChange={onChange} options={users} />
            <FormField label="Observacoes" name="notes" value={form.notes} onChange={onChange} type="textarea" />
          </div>
        );
      }}
    />
  );
}
