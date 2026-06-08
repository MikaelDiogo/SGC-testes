import { FormEvent, useEffect, useState } from 'react';
import { assetsApi, movementsApi, sectorsApi } from '../../services/resources';
import { getErrorMessage } from '../../services/api';
import type { Movement } from '../../types/entities';
import { useAuth } from '../../hooks/useAuth';

export default function Movements() {
  const { user } = useAuth();
  const [items, setItems] = useState<Movement[]>([]);
  const [assets, setAssets] = useState<{ value: number; label: string }[]>([]);
  const [sectors, setSectors] = useState<{ value: number; label: string }[]>([]);
  const [form, setForm] = useState({ assetId: '', toSectorId: '', reason: '' });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(true);

  const load = async () => {
    setLoading(true);
    try {
      const [movements, assetList, sectorList] = await Promise.all([
        movementsApi.list(),
        assetsApi.list(),
        sectorsApi.list(),
      ]);
      setItems(movements);
      setAssets(assetList.map((a) => ({ value: a.id, label: `${a.patrimonyTag} - ${a.productName ?? ''}` })));
      setSectors(sectorList.map((s) => ({ value: s.id, label: s.name })));
    } catch (err) {
      setError(getErrorMessage(err));
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    load();
  }, []);

  const handleSubmit = async (e: FormEvent) => {
    e.preventDefault();
    setError('');
    try {
      await movementsApi.create({
        assetId: Number(form.assetId),
        toSectorId: Number(form.toSectorId),
        movedById: user?.id,
        reason: form.reason || undefined,
      });
      setForm({ assetId: '', toSectorId: '', reason: '' });
      await load();
    } catch (err) {
      setError(getErrorMessage(err));
    }
  };

  return (
    <div className="page">
      <div className="page-header">
        <h1>Movimentacoes de Patrimonio</h1>
      </div>

      {error && <div className="alert alert-error">{error}</div>}

      <div className="card" style={{ marginBottom: '1.5rem' }}>
        <h3 style={{ marginBottom: '1rem' }}>Registrar Movimentacao</h3>
        <form onSubmit={handleSubmit}>
          <div className="form-grid">
            <div className="form-group">
              <label>Ativo</label>
              <select
                value={form.assetId}
                onChange={(e) => setForm({ ...form, assetId: e.target.value })}
                required
              >
                <option value="">Selecione...</option>
                {assets.map((a) => (
                  <option key={a.value} value={a.value}>{a.label}</option>
                ))}
              </select>
            </div>
            <div className="form-group">
              <label>Setor Destino</label>
              <select
                value={form.toSectorId}
                onChange={(e) => setForm({ ...form, toSectorId: e.target.value })}
                required
              >
                <option value="">Selecione...</option>
                {sectors.map((s) => (
                  <option key={s.value} value={s.value}>{s.label}</option>
                ))}
              </select>
            </div>
            <div className="form-group">
              <label>Motivo</label>
              <input
                value={form.reason}
                onChange={(e) => setForm({ ...form, reason: e.target.value })}
              />
            </div>
          </div>
          <button type="submit" className="btn btn-primary" style={{ marginTop: '1rem' }}>
            Registrar
          </button>
        </form>
      </div>

      <div className="card table-wrap">
        {loading ? (
          <div className="loading">Carregando...</div>
        ) : (
          <table>
            <thead>
              <tr>
                <th>Data</th>
                <th>Ativo</th>
                <th>De</th>
                <th>Para</th>
                <th>Responsavel</th>
                <th>Motivo</th>
              </tr>
            </thead>
            <tbody>
              {items.map((m) => (
                <tr key={m.id}>
                  <td>{new Date(m.movementDate).toLocaleString('pt-BR')}</td>
                  <td>{m.assetTag}</td>
                  <td>{m.fromSectorName ?? '-'}</td>
                  <td>{m.toSectorName}</td>
                  <td>{m.movedByName ?? '-'}</td>
                  <td>{m.reason ?? '-'}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
}
