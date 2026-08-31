import { useState, useRef, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { FaBars, FaBell, FaUserCircle, FaSignOutAlt, FaCog, FaUser } from 'react-icons/fa';
import { useAuth } from '../../context/AuthContext';
import './Navbar.css';

const Navbar = ({ onMenuClick }) => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const [dropdownOpen, setDropdownOpen] = useState(false);
  const dropdownRef = useRef(null);

  useEffect(() => {
    const handleClickOutside = (e) => {
      if (dropdownRef.current && !dropdownRef.current.contains(e.target)) {
        setDropdownOpen(false);
      }
    };
    document.addEventListener('mousedown', handleClickOutside);
    return () => document.removeEventListener('mousedown', handleClickOutside);
  }, []);

  const handleLogout = async () => {
    await logout();
    navigate('/login');
  };

  return (
    <header className="navbar">
      <div className="navbar-left">
        <button className="menu-btn" onClick={onMenuClick} aria-label="Toggle menu">
          <FaBars />
        </button>
        <div className="page-title">
          <h1>DomainVerse</h1>
          <span className="subtitle">Enterprise Platform</span>
        </div>
      </div>
      <div className="navbar-right">
        <button className="icon-btn" aria-label="Notifications">
          <FaBell />
          <span className="notification-dot" />
        </button>
        <div className="user-menu" ref={dropdownRef}>
          <button
            className="user-btn"
            onClick={() => setDropdownOpen(!dropdownOpen)}
            aria-expanded={dropdownOpen}
          >
            <FaUserCircle className="user-avatar" />
            <div className="user-info">
              <span className="user-name">{user?.fullName || user?.username || 'User'}</span>
              <span className="user-role">
                {user?.roles?.[0] || 'User'}
              </span>
            </div>
          </button>
          {dropdownOpen && (
            <div className="dropdown-menu">
              <button className="dropdown-item" onClick={() => { setDropdownOpen(false); navigate('/profile'); }}>
                <FaUser /> Profile
              </button>
              <button className="dropdown-item" onClick={() => { setDropdownOpen(false); navigate('/settings'); }}>
                <FaCog /> Settings
              </button>
              <div className="dropdown-divider" />
              <button className="dropdown-item danger" onClick={handleLogout}>
                <FaSignOutAlt /> Logout
              </button>
            </div>
          )}
        </div>
      </div>
    </header>
  );
};

export default Navbar;
