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
  { path: '/fintech', label: 'FinTech', icon: FaUniversity },
  { path: '/healthcare', label: 'Healthcare', icon: FaHospital },
  { path: '/cybersecurity', label: 'Cybersecurity', icon: FaShieldAlt },
  { path: '/networking', label: 'Networking', icon: FaNetworkWired },
  { path: '/embedded', label: 'Embedded', icon: FaMicrochip },
  { path: '/logistics', label: 'Logistics', icon: FaTruck },
  { path: '/education', label: 'Education', icon: FaGraduationCap },
  { path: '/agriculture', label: 'Agriculture', icon: FaSeedling },
  { path: '/legal', label: 'LegalTech', icon: FaBalanceScale },
  { path: '/insurance', label: 'InsurTech', icon: FaFileContract },
  { path: '/proptech', label: 'PropTech', icon: FaBuilding },
  { path: '/reports', label: 'Reports', icon: FaChartBar },
  { path: '/analytics', label: 'Analytics', icon: FaChartLine },
  { path: '/notifications', label: 'Notifications', icon: FaBell },
  { path: '/audit', label: 'Audit Logs', icon: FaHistory },
  { path: '/settings', label: 'Settings', icon: FaCog },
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
