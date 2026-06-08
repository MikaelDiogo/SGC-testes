import { NavLink, Outlet } from 'react-router-dom';
import { useAuth } from '../../hooks/useAuth';
import styles from './Layout.module.css';

const menuItems = [
  { to: '/', label: 'Dashboard' },
  { to: '/empresa', label: 'Empresa' },
  { to: '/funcionarios', label: 'Funcionarios' },
  { to: '/marcas', label: 'Marcas' },
  { to: '/materiais', label: 'Materiais' },
  { to: '/estrutura-fisica', label: 'Estrutura Fisica' },
  { to: '/setores', label: 'Setores' },
  { to: '/produtos', label: 'Produtos' },
  { to: '/patrimonio', label: 'Patrimonio' },
  { to: '/movimentacoes', label: 'Movimentacoes' },
  { to: '/ordens-servico', label: 'Ordens de Servico' },
  { to: '/relatorios', label: 'Relatorios' },
];

export default function Layout() {
  const { user, logout } = useAuth();

  return (
    <div className={styles.layout}>
      <aside className={styles.sidebar}>
        <div className={styles.brand}>
          <h2>SGC</h2>
          <span>Gerenciamento e Controle</span>
        </div>
        <nav className={styles.nav}>
          {menuItems.map((item) => (
            <NavLink
              key={item.to}
              to={item.to}
              end={item.to === '/'}
              className={({ isActive }) => (isActive ? 'active' : '')}
            >
              {item.label}
            </NavLink>
          ))}
        </nav>
        <div className={styles.footer}>
          <div className={styles.userInfo}>
            {user?.name}
            <br />
            <small>{user?.role}</small>
          </div>
          <button type="button" className="btn btn-secondary btn-sm" onClick={logout}>
            Sair
          </button>
        </div>
      </aside>
      <main className={styles.main}>
        <Outlet />
      </main>
    </div>
  );
}
