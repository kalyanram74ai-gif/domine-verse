import { useEffect, useState } from 'react';
import {
  FaUsers,
  FaGlobe,
  FaUserCheck,
  FaLayerGroup,
  FaUniversity,
  FaHospital,
  FaShieldAlt,
  FaNetworkWired,
  FaMicrochip,
  FaTruck,
  FaGraduationCap,
  FaSeedling,
  FaBalanceScale,
  FaFileContract,
  FaBuilding,
} from 'react-icons/fa';
import { dashboardService } from '../services/dashboardService';
import { domainService } from '../services/domainService';
import { useAuth } from '../context/AuthContext';
import './DashboardPage.css';

const domainIcons = {
  FINTECH: FaUniversity,
  HEALTHCARE: FaHospital,
  CYBERSECURITY: FaShieldAlt,
  NETWORKING: FaNetworkWired,
  EMBEDDED: FaMicrochip,
  LOGISTICS: FaTruck,
  EDUCATION: FaGraduationCap,
  AGRICULTURE: FaSeedling,
  LEGAL: FaBalanceScale,
  INSURANCE: FaFileContract,
  PROPTECH: FaBuilding,
};

const DashboardPage = () => {
  const { user } = useAuth();
  const [stats, setStats] = useState(null);
  const [domains, setDomains] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchData = async () => {
      try {
        const [statsRes, domainsRes] = await Promise.all([
          dashboardService.getStats(),
          domainService.getActiveDomains(),
        ]);
        if (statsRes.success) setStats(statsRes.data);
        if (domainsRes.success) setDomains(domainsRes.data || []);
      } catch (err) {
        console.error('Failed to load dashboard data', err);
      } finally {
        setLoading(false);
      }
    };
    fetchData();
  }, []);

  const statCards = [
    {
      label: 'Total Users',
      value: stats?.totalUsers ?? '—',
      icon: FaUsers,
      color: '#3b82f6',
      bg: 'rgba(59, 130, 246, 0.1)',
    },
    {
      label: 'Active Users',
      value: stats?.activeUsers ?? '—',
      icon: FaUserCheck,
      color: '#10b981',
      bg: 'rgba(16, 185, 129, 0.1)',
    },
    {
      label: 'Total Domains',
      value: stats?.totalDomains ?? '—',
      icon: FaGlobe,
      color: '#8b5cf6',
      bg: 'rgba(139, 92, 246, 0.1)',
    },
    {
      label: 'Active Domains',
      value: stats?.activeDomains ?? '—',
      icon: FaLayerGroup,
      color: '#f59e0b',
      bg: 'rgba(245, 158, 11, 0.1)',
    },
  ];

  if (loading) {
    return (
      <div className="dashboard-loading">
        <div className="spinner" />
        <p>Loading dashboard...</p>
      </div>
    );
  }

  return (
    <div className="dashboard">
      <div className="dashboard-header">
        <div>
          <h1>Welcome, {user?.firstName || user?.username || 'User'}</h1>
          <p>DomainVerse Multi-Domain Industry Management Platform</p>
        </div>
      </div>

      <div className="stats-grid">
        {statCards.map((card) => (
          <div key={card.label} className="stat-card">
            <div className="stat-icon" style={{ background: card.bg, color: card.color }}>
              <card.icon />
            </div>
            <div className="stat-content">
              <span className="stat-value">{card.value}</span>
              <span className="stat-label">{card.label}</span>
            </div>
          </div>
        ))}
      </div>

      <div className="section">
        <h2>Industry Domains</h2>
        <p className="section-desc">
          Specialised management modules for 11 industry verticals. Domain modules will be enabled in subsequent phases.
        </p>
        <div className="domains-grid">
          {domains.map((domain) => {
            const Icon = domainIcons[domain.code] || FaGlobe;
            return (
              <div
                key={domain.id}
                className="domain-card"
                style={{ '--domain-color': domain.color || '#3b82f6' }}
              >
                <div className="domain-icon" style={{ background: `${domain.color}18`, color: domain.color }}>
                  <Icon />
                </div>
                <div className="domain-info">
                  <h3>{domain.name}</h3>
                  <p>{domain.description}</p>
                </div>
                <span className="domain-status">{domain.status || 'ACTIVE'}</span>
              </div>
            );
          })}
        </div>
      </div>

      <div className="section">
        <h2>Platform Overview</h2>
        <div className="overview-cards">
          <div className="overview-card">
            <h3>Phase 1 Complete</h3>
            <ul>
              <li>JWT Authentication & Authorization</li>
              <li>User, Role & Permission Management</li>
              <li>Domain Registry (11 industries)</li>
              <li>Role-Based Access Control</li>
              <li>Enterprise Dashboard & Navigation</li>
            </ul>
          </div>
          <div className="overview-card">
            <h3>Coming Next</h3>
            <ul>
              <li>Phase 2: FinTech Domain</li>
              <li>Phase 3: Healthcare Domain</li>
              <li>Phase 4: Cybersecurity & Networking</li>
              <li>Phases 5–11: Remaining Domains</li>
              <li>Phase 12: Reports, Analytics & Audit</li>
            </ul>
          </div>
        </div>
      </div>
    </div>
  );
};

export default DashboardPage;
