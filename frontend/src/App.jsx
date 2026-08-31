<<<<<<< HEAD
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';
import ProtectedRoute from './components/auth/ProtectedRoute';
import MainLayout from './components/layout/MainLayout';
import LoginPage from './pages/LoginPage';
import RegisterPage from './pages/RegisterPage';
import DashboardPage from './pages/DashboardPage';
import UsersPage from './pages/UsersPage';
import FinTechPage from './pages/domains/FinTechPage';
import HealthcarePage from './pages/domains/HealthcarePage';
import CybersecurityPage from './pages/domains/CybersecurityPage';
import NetworkingPage from './pages/domains/NetworkingPage';
import EmbeddedPage from './pages/domains/EmbeddedPage';
import LogisticsPage from './pages/domains/LogisticsPage';
import EducationPage from './pages/domains/EducationPage';
import AgriculturePage from './pages/domains/AgriculturePage';
import LegalTechPage from './pages/domains/LegalTechPage';
import InsurTechPage from './pages/domains/InsurTechPage';
import PropTechPage from './pages/domains/PropTechPage';
import SettingsPage from './pages/SettingsPage';
import ReportsPage from './pages/ReportsPage';
import ProfilePage from './pages/ProfilePage';
import './App.css';

function App() {
  return (
    <BrowserRouter>
      <AuthProvider>
        <Routes>
          <Route path="/login" element={<LoginPage />} />
          <Route path="/register" element={<RegisterPage />} />
          <Route path="/" element={<ProtectedRoute><MainLayout /></ProtectedRoute>}>
            <Route index element={<Navigate to="/dashboard" replace />} />
            <Route path="dashboard" element={<DashboardPage />} />
            <Route path="users" element={<UsersPage />} />
            <Route path="fintech" element={<FinTechPage />} />
            <Route path="healthcare" element={<HealthcarePage />} />
            <Route path="cybersecurity" element={<CybersecurityPage />} />
            <Route path="networking" element={<NetworkingPage />} />
            <Route path="embedded" element={<EmbeddedPage />} />
            <Route path="logistics" element={<LogisticsPage />} />
            <Route path="education" element={<EducationPage />} />
            <Route path="agriculture" element={<AgriculturePage />} />
            <Route path="legal" element={<LegalTechPage />} />
            <Route path="insurance" element={<InsurTechPage />} />
            <Route path="proptech" element={<PropTechPage />} />
            <Route path="settings" element={<SettingsPage />} />
            <Route path="profile" element={<ProfilePage />} />
            <Route path="reports" element={<ReportsPage />} />
            <Route path="*" element={<Navigate to="/dashboard" replace />} />
          </Route>
        </Routes>
      </AuthProvider>
    </BrowserRouter>
  );
}

export default App;
=======
import React from 'react';
import { BrowserRouter } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';
import { NotificationProvider } from './context/NotificationContext';
import { ThemeProvider } from './context/ThemeContext';
import { AppRoutes } from './routes/AppRoutes';

export default function App() {
  return (
    <BrowserRouter>
      <ThemeProvider>
        <AuthProvider>
          <NotificationProvider>
            <AppRoutes />
          </NotificationProvider>
        </AuthProvider>
      </ThemeProvider>
    </BrowserRouter>
  );
}
>>>>>>> 14080663157351ab005a04f65e97a7b6a262b4f6
