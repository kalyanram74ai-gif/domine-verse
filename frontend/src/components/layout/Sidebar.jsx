import { NavLink } from 'react-router-dom';
import {
  FaTachometerAlt,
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
  FaChartBar,
  FaChartLine,
  FaBell,
  FaHistory,
  FaCog,
  FaUsers,
  FaTimes,
} from 'react-icons/fa';
import './Sidebar.css';

const menuItems = [
  { path: '/dashboard', label: 'Dashboard', icon: FaTachometerAlt },
  { path: '/users', label: 'Users', icon: FaUsers },
  { path: '/fintech', label: 'FinTech', icon: FaUniversity, comingSoon: true },
  { path: '/healthcare', label: 'Healthcare', icon: FaHospital, comingSoon: true },
  { path: '/cybersecurity', label: 'Cybersecurity', icon: FaShieldAlt, comingSoon: true },
  { path: '/networking', label: 'Networking', icon: FaNetworkWired, comingSoon: true },
  { path: '/embedded', label: 'Embedded', icon: FaMicrochip, comingSoon: true },
  { path: '/logistics', label: 'Logistics', icon: FaTruck, comingSoon: true },
  { path: '/education', label: 'Education', icon: FaGraduationCap, comingSoon: true },
  { path: '/agriculture', label: 'Agriculture', icon: FaSeedling, comingSoon: true },
  { path: '/legal', label: 'LegalTech', icon: FaBalanceScale, comingSoon: true },
  { path: '/insurance', label: 'InsurTech', icon: FaFileContract, comingSoon: true },
  { path: '/proptech', label: 'PropTech', icon: FaBuilding, comingSoon: true },
  { path: '/reports', label: 'Reports', icon: FaChartBar, comingSoon: true },
  { path: '/analytics', label: 'Analytics', icon: FaChartLine, comingSoon: true },
  { path: '/notifications', label: 'Notifications', icon: FaBell, comingSoon: true },
  { path: '/audit', label: 'Audit Logs', icon: FaHistory, comingSoon: true },
  { path: '/settings', label: 'Settings', icon: FaCog, comingSoon: true },
];

const Sidebar = ({ isOpen, onClose }) => {
  return (
    <>
      <div className={`sidebar-overlay ${isOpen ? 'visible' : ''}`} onClick={onClose} />
      <aside className={`sidebar ${isOpen ? 'open' : ''}`}>
        <div className="sidebar-header">
          <div className="sidebar-brand">
            <span className="brand-icon">DV</span>
            <div className="brand-text">
              <span className="brand-name">DomainVerse</span>
              <span className="brand-tagline">Multi-Domain Platform</span>
            </div>
          </div>
          <button className="sidebar-close" onClick={onClose} aria-label="Close sidebar">
            <FaTimes />
          </button>
        </div>
        <nav className="sidebar-nav">
          {menuItems.map((item) => (
            <NavLink
              key={item.path}
              to={item.comingSoon ? '#' : item.path}
              className={({ isActive }) =>
                `nav-item ${isActive && !item.comingSoon ? 'active' : ''} ${item.comingSoon ? 'coming-soon' : ''}`
              }
              onClick={(e) => {
                if (item.comingSoon) e.preventDefault();
                onClose();
              }}
            >
              <item.icon className="nav-icon" />
              <span className="nav-label">{item.label}</span>
              {item.comingSoon && <span className="badge-soon">Soon</span>}
            </NavLink>
          ))}
        </nav>
        <div className="sidebar-footer">
          <span className="version">v1.0.0 · Phase 1</span>
        </div>
      </aside>
    </>
  );
};

export default Sidebar;
