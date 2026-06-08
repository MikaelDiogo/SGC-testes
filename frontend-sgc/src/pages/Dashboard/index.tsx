import { useEffect, useState } from 'react';
import { reportsApi } from '../../services/resources';
import { getErrorMessage } from '../../services/api';
import type { DashboardReport } from '../../types/entities';
import styles from './Dashboard.module.css';

export default function Dashboard() {
  const [data, setData] = useState<DashboardReport | null>(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    reportsApi
      .dashboard()
      .then(setData)
      .catch((err) => setError(getErrorMessage(err)))
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <div className="page loading">Carregando dashboard...</div>;
  if (error) return <div className="page alert alert-error">{error}</div>;
  if (!data) return null;

  const stats = [
    { label: 'Total de Patrimonio', value: data.totalAssets },
    { label: 'Ativos', value: data.activeAssets },
    { label: 'Em Manutencao', value: data.maintenanceAssets },
    { label: 'Baixados', value: data.decommissionedAssets },
    { label: 'OS Abertas', value: data.openServiceOrders },
    { label: 'Auditorias Pendentes', value: data.pendingAudits },
    { label: 'Funcionarios', value: data.totalEmployees },
    { label: 'Setores', value: data.totalSectors },
  ];

  return (
    <div className="page">
      <div className="page-header">
        <h1>Dashboard</h1>
      </div>

      <div className={styles.grid}>
        {stats.map((s) => (
          <div key={s.label} className={styles.stat}>
            <label>{s.label}</label>
            <strong>{s.value}</strong>
          </div>
        ))}
      </div>

      <div className={styles.charts}>
        <div className="card">
          <h3 style={{ marginBottom: '1rem' }}>Patrimonio por Setor</h3>
          {Object.keys(data.assetsBySector).length === 0 ? (
            <p className="empty">Sem dados</p>
          ) : (
            <ul className={styles.list}>
              {Object.entries(data.assetsBySector).map(([sector, count]) => (
                <li key={sector}>
                  <span>{sector}</span>
                  <strong>{count}</strong>
                </li>
              ))}
            </ul>
          )}
        </div>
        <div className="card">
          <h3 style={{ marginBottom: '1rem' }}>Ordens de Servico por Status</h3>
          {Object.keys(data.serviceOrdersByStatus).length === 0 ? (
            <p className="empty">Sem dados</p>
          ) : (
            <ul className={styles.list}>
              {Object.entries(data.serviceOrdersByStatus).map(([status, count]) => (
                <li key={status}>
                  <span>{status.replace(/_/g, ' ')}</span>
                  <strong>{count}</strong>
                </li>
              ))}
            </ul>
          )}
        </div>
      </div>
    </div>
  );
}
