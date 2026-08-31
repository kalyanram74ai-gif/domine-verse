import { useState } from 'react';
import { useAuth } from '../context/AuthContext';
import PageHeader from '../components/common/PageHeader';
import FormField from '../components/common/FormField';
import './SettingsPage.css';

const SettingsPage = () => {
  const { user } = useAuth();
  const [profile, setProfile] = useState({
    firstName: user?.firstName || '',
    lastName: user?.lastName || '',
    email: user?.email || '',
    phone: user?.phone || '',
  });
  const [prefs, setPrefs] = useState({
    theme: 'light',
    language: 'en',
    emailNotifications: true,
    pushNotifications: false,
    timezone: 'UTC',
  });
  const [saved, setSaved] = useState(false);

  const handleProfileChange = (e) => {
    setProfile({ ...profile, [e.target.name]: e.target.value });
    setSaved(false);
  };

  const handlePrefChange = (e) => {
    const { name, value, type, checked } = e.target;
    setPrefs({ ...prefs, [name]: type === 'checkbox' ? checked : value });
    setSaved(false);
  };

  const handleSave = (e) => {
    e.preventDefault();
    setSaved(true);
    setTimeout(() => setSaved(false), 3000);
  };

  return (
    <div className="settings-page">
      <PageHeader title="Settings" subtitle="Manage your profile and preferences" />
      {saved && <div className="settings-success">Settings saved successfully</div>}
      <form onSubmit={handleSave}>
        <div className="settings-section">
          <h2>Profile</h2>
          <div className="settings-grid">
            <FormField label="First Name" name="firstName" value={profile.firstName} onChange={handleProfileChange} />
            <FormField label="Last Name" name="lastName" value={profile.lastName} onChange={handleProfileChange} />
            <FormField label="Email" name="email" type="email" value={profile.email} onChange={handleProfileChange} />
            <FormField label="Phone" name="phone" value={profile.phone} onChange={handleProfileChange} />
          </div>
        </div>
        <div className="settings-section">
          <h2>Preferences</h2>
          <div className="settings-grid">
            <FormField label="Theme" name="theme" type="select" value={prefs.theme} onChange={handlePrefChange}
              options={[{ value: 'light', label: 'Light' }, { value: 'dark', label: 'Dark' }, { value: 'system', label: 'System' }]} />
            <FormField label="Language" name="language" type="select" value={prefs.language} onChange={handlePrefChange}
              options={[{ value: 'en', label: 'English' }, { value: 'es', label: 'Spanish' }, { value: 'fr', label: 'French' }]} />
            <FormField label="Timezone" name="timezone" type="select" value={prefs.timezone} onChange={handlePrefChange}
              options={[{ value: 'UTC', label: 'UTC' }, { value: 'America/New_York', label: 'Eastern' }, { value: 'Asia/Kolkata', label: 'IST' }]} />
          </div>
          <div className="settings-checks">
            <label className="check-label">
              <input type="checkbox" name="emailNotifications" checked={prefs.emailNotifications} onChange={handlePrefChange} />
              Email notifications
            </label>
            <label className="check-label">
              <input type="checkbox" name="pushNotifications" checked={prefs.pushNotifications} onChange={handlePrefChange} />
              Push notifications
            </label>
          </div>
        </div>
        <button type="submit" className="settings-save">Save Changes</button>
      </form>
    </div>
  );
};

export default SettingsPage;
