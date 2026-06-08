import { useEffect, useState } from 'react';
import { auditsApi, reportsApi } from '../../services/resources';
import { getErrorMessage } from '../../services/api';
import type { Audit, DashboardReport } from '../../types/entities';
import styles from '../Dashboard/Dashboard.module.css';

export default function Reports() {
  const [dashboard, setDashboard] = useState<DashboardReport | null>(null);
  const [audits, setAudits] = useState<Audit[]>([]);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    Promise.all([reportsApi.dashboard(), auditsApi.list()])
      .then(([dash, auditList]) => {
        setDashboard(dash);
        setAudits(auditList);
      })
      .catch((err) => setError(getErrorMessage(err)))
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <div className="page loading">Carregando relatorios...</div>;
  if (error) return <div className="page alert alert-error">{error}</div>;

  return (
    <div className="page">
      <div className="page-header">
        <h1>Relatorios</h1>
      </div>

      {dashboard && (
        <div className={styles.grid} style={{ marginBottom: '1.5rem' }}>
          <div className={styles.stat}>
            <label>Patrimonio Total</label>
            <strong>{dashboard.totalAssets}</strong>
          </div>
          <div className={styles.stat}>
            <label>Valor em Manutencao</label>
            <strong>{dashboard.maintenanceAssets}</strong>
          </div>
          <div className={styles.stat}>
            <label>OS em Aberto</label>
            <strong>{dashboard.openServiceOrders}</strong>
          </div>
          <div className={styles.stat}>
            <label>Auditorias Pendentes</label>
            <strong>{dashboard.pendingAudits}</strong>
          </div>
        </div>
      )}

      <div className="card table-wrap">
        <h3 style={{ marginBottom: '1rem' }}>Historico de Auditorias</h3>
        {audits.length === 0 ? (
          <p className="empty">Nenhuma auditoria registrada.</p>
        ) : (
          <table>
            <thead>
              <tr>
                <th>Titulo</th>
                <th>Data</th>
                <th>Auditor</th>
                <th>Setor</th>
                <th>Status</th>
                <th>Achados</th>
              </tr>
            </thead>
            <tbody>
              {audits.map((a) => (
                <tr key={a.id}>
                  <td>{a.title}</td>
                  <td>{new Date(a.auditDate).toLocaleString('pt-BR')}</td>
                  <td>{a.auditorName ?? '-'}</td>
                  <td>{a.sectorName ?? '-'}</td>
                  <td><span className="badge badge-info">{a.status}</span></td>
                  <td>{a.findings ?? '-'}</td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
}
