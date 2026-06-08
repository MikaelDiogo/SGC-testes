import { useCallback, useEffect, useState, type FormEvent, type ReactNode } from 'react';
import { getErrorMessage } from '../services/api';

export interface CrudFormContext {
  form: Record<string, unknown>;
  setForm: (form: Record<string, unknown>) => void;
}

interface CrudPageProps<T extends { id: number }> {
  title: string;
  load: () => Promise<T[]>;
  onCreate: (data: Record<string, unknown>) => Promise<unknown>;
  onUpdate: (id: number, data: Record<string, unknown>) => Promise<unknown>;
  onDelete: (id: number) => Promise<unknown>;
  columns: { key: keyof T | string; label: string; render?: (item: T) => ReactNode }[];
  formFields: (item: T | null, ctx: CrudFormContext) => ReactNode;
  getInitialForm?: (item: T | null) => Record<string, unknown>;
}

export default function CrudPage<T extends { id: number }>({
  title,
  load,
  onCreate,
  onUpdate,
  onDelete,
  columns,
  formFields,
  getInitialForm,
}: CrudPageProps<T>) {
  const [items, setItems] = useState<T[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [modalOpen, setModalOpen] = useState(false);
  const [editing, setEditing] = useState<T | null>(null);
  const [form, setForm] = useState<Record<string, unknown>>({});

  const fetchItems = useCallback(async () => {
    setLoading(true);
    setError('');
    try {
      setItems(await load());
    } catch (err) {
      setError(getErrorMessage(err));
    } finally {
      setLoading(false);
    }
  }, [load]);

  useEffect(() => {
    fetchItems();
  }, [fetchItems]);

  const openCreate = () => {
    setEditing(null);
    setForm(getInitialForm ? getInitialForm(null) : {});
    setModalOpen(true);
  };

  const openEdit = (item: T) => {
    setEditing(item);
    setForm(getInitialForm ? getInitialForm(item) : { ...item });
    setModalOpen(true);
  };

  const handleSubmit = async (e: FormEvent) => {
    e.preventDefault();
    setError('');
    try {
      if (editing) {
        await onUpdate(editing.id, form);
      } else {
        await onCreate(form);
      }
      setModalOpen(false);
      await fetchItems();
    } catch (err) {
      setError(getErrorMessage(err));
    }
  };

  const handleDelete = async (id: number) => {
    if (!confirm('Confirma a exclusao?')) return;
    setError('');
    try {
      await onDelete(id);
      await fetchItems();
    } catch (err) {
      setError(getErrorMessage(err));
    }
  };

  return (
    <div className="page">
      <div className="page-header">
        <h1>{title}</h1>
        <button type="button" className="btn btn-primary" onClick={openCreate}>
          Novo
        </button>
      </div>

      {error && <div className="alert alert-error">{error}</div>}

      <div className="card table-wrap">
        {loading ? (
          <div className="loading">Carregando...</div>
        ) : items.length === 0 ? (
          <div className="empty">Nenhum registro encontrado.</div>
        ) : (
          <table>
            <thead>
              <tr>
                {columns.map((col) => (
                  <th key={String(col.key)}>{col.label}</th>
                ))}
                <th>Acoes</th>
              </tr>
            </thead>
            <tbody>
              {items.map((item) => (
                <tr key={item.id}>
                  {columns.map((col) => (
                    <td key={String(col.key)}>
                      {col.render ? col.render(item) : String((item as Record<string, unknown>)[col.key as string] ?? '-')}
                    </td>
                  ))}
                  <td>
                    <button type="button" className="btn btn-secondary btn-sm" onClick={() => openEdit(item)}>
                      Editar
                    </button>{' '}
                    <button type="button" className="btn btn-danger btn-sm" onClick={() => handleDelete(item.id)}>
                      Excluir
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>

      {modalOpen && (
        <div className="modal-overlay" onClick={() => setModalOpen(false)}>
          <div className="modal" onClick={(e) => e.stopPropagation()}>
            <h2>{editing ? 'Editar' : 'Novo'} {title}</h2>
            <form onSubmit={handleSubmit}>
              {formFields(editing, { form, setForm })}
              <div className="modal-actions">
                <button type="button" className="btn btn-secondary" onClick={() => setModalOpen(false)}>
                  Cancelar
                </button>
                <button type="submit" className="btn btn-primary">
                  Salvar
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}

export function FormField({
  label,
  name,
  value,
  onChange,
  type = 'text',
  required,
  options,
}: {
  label: string;
  name: string;
  value: unknown;
  onChange: (name: string, value: unknown) => void;
  type?: string;
  required?: boolean;
  options?: { value: string | number; label: string }[];
}) {
  return (
    <div className="form-group">
      <label htmlFor={name}>{label}</label>
      {options ? (
        <select
          id={name}
          value={value != null ? String(value) : ''}
          onChange={(e) => onChange(name, e.target.value ? Number(e.target.value) || e.target.value : '')}
          required={required}
        >
          <option value="">Selecione...</option>
          {options.map((opt) => (
            <option key={opt.value} value={opt.value}>
              {opt.label}
            </option>
          ))}
        </select>
      ) : type === 'textarea' ? (
        <textarea
          id={name}
          value={String(value ?? '')}
          onChange={(e) => onChange(name, e.target.value)}
          required={required}
        />
      ) : (
        <input
          id={name}
          type={type}
          value={value != null ? (type === 'number' ? Number(value) : String(value)) : ''}
          onChange={(e) =>
            onChange(name, type === 'number' ? (e.target.value ? Number(e.target.value) : '') : e.target.value)
          }
          required={required}
        />
      )}
    </div>
  );
}
