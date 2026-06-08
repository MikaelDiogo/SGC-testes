import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom';
import Layout from '../components/Layout';
import ProtectedRoute from './ProtectedRoute';
import Login from '../pages/Login';
import Dashboard from '../pages/Dashboard';
import Company from '../pages/Company';
import Employees from '../pages/Employees';
import Brands from '../pages/Brands';
import Materials from '../pages/Materials';
import PhysicalStructure from '../pages/PhysicalStructure';
import Sectors from '../pages/Sectors';
import Products from '../pages/Products';
import Assets from '../pages/Assets';
import Movements from '../pages/Movements';
import ServiceOrders from '../pages/ServiceOrders';
import Reports from '../pages/Reports';

export default function AppRoutes() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/login" element={<Login />} />
        <Route element={<ProtectedRoute />}>
          <Route element={<Layout />}>
            <Route path="/" element={<Dashboard />} />
            <Route path="/empresa" element={<Company />} />
            <Route path="/funcionarios" element={<Employees />} />
            <Route path="/marcas" element={<Brands />} />
            <Route path="/materiais" element={<Materials />} />
            <Route path="/estrutura-fisica" element={<PhysicalStructure />} />
            <Route path="/setores" element={<Sectors />} />
            <Route path="/produtos" element={<Products />} />
            <Route path="/patrimonio" element={<Assets />} />
            <Route path="/movimentacoes" element={<Movements />} />
            <Route path="/ordens-servico" element={<ServiceOrders />} />
            <Route path="/relatorios" element={<Reports />} />
          </Route>
        </Route>
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </BrowserRouter>
  );
}
