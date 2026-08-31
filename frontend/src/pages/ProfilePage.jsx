import { useState } from 'react';
import { useAuth } from '../context/AuthContext';
import PageHeader from '../components/common/PageHeader';
import FormField from '../components/common/FormField';
import StatCard from '../components/common/StatCard';
import { FaUser, FaEnvelope, FaShieldAlt, FaClock } from 'react-icons/fa';
import { formatDateTime } from '../utils/formatters';

const ProfilePage = () => {
  const { user, refreshUser } = useAuth();
  const [editing, setEditing] = useState(false);
  const [form, setForm] = useState({
    firstName: user?.firstName || '',
    lastName: user?.lastName || '',
    phone: user?.phone || '',
  });
  const [message, setMessage] = useState('');

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSave = async (e) => {
    e.preventDefault();
    setMessage('Profile updated (local). Connect to user update API for persistence.');
    setEditing(false);
    if (refreshUser) refreshUser();
  };

  return (
    <div style={{ maxWidth: 800 }}>
      <PageHeader title="My Profile" subtitle="View and update your account information" />
      {message && <div className="settings-success">{message}</div>}
      <div className="reports-stats" style={{ marginBottom: '1.5rem' }}>
        <StatCard label="Username" value={user?.username || '—'} icon={FaUser} color="#3b82f6" />
        <StatCard label="Email" value={user?.email || '—'} icon={FaEnvelope} color="#10b981" />
        <StatCard label="Roles" value={(user?.roles || []).length} icon={FaShieldAlt} color="#8b5cf6" />
        <StatCard label="Member since" value={formatDateTime(user?.createdAt)} icon={FaClock} color="#f59e0b" />
      </div>
      <div className="card">
        <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: '1rem' }}>
          <h3 style={{ margin: 0 }}>Personal Information</h3>
          <button className="btn-secondary" onClick={() => setEditing(!editing)}>
            {editing ? 'Cancel' : 'Edit'}
          </button>
        </div>
        {editing ? (
          <form onSubmit={handleSave}>
            <div className="settings-grid">
              <FormField label="First Name" name="firstName" value={form.firstName} onChange={handleChange} />
              <FormField label="Last Name" name="lastName" value={form.lastName} onChange={handleChange} />
              <FormField label="Phone" name="phone" value={form.phone} onChange={handleChange} />
            </div>
            <button type="submit" className="btn-primary">Save</button>
          </form>
        ) : (
          <div>
            <p><strong>Name:</strong> {user?.fullName || user?.username}</p>
            <p><strong>Email:</strong> {user?.email}</p>
            <p><strong>Phone:</strong> {user?.phone || '—'}</p>
            <p><strong>Roles:</strong> {(user?.roles || []).join(', ') || '—'}</p>
            <p><strong>Status:</strong> {user?.status || '—'}</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default ProfilePage;
