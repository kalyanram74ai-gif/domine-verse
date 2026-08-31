import { useEffect, useState } from 'react';
import api from '../../services/api';
import StatCard from '../common/StatCard';
import { FaDatabase, FaCheckCircle, FaClock, FaExclamationTriangle } from 'react-icons/fa';

const DomainSummaryWidget = ({ domainCode, title, color = '#3b82f6' }) => {
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const load = async () => {
      try {
        const res = await api.get(`/api/${domainCode.toLowerCase()}/reports/overview`);
        if (res.data?.success) setStats(res.data.data);
      } catch {
        setStats(null);
      } finally {
        setLoading(false);
      }
    };
    load();
  }, [domainCode]);

  if (loading) {
    return <div className="card" style={{ minHeight: 120, display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
      <div className="spinner" />
    </div>;
  }

  return (
    <div className="card">
      <h3 style={{ margin: '0 0 1rem', fontSize: '1rem', color: color }}>{title || domainCode}</h3>
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(120px, 1fr))', gap: '0.75rem' }}>
        <StatCard label="Total" value={stats?.totalRecords ?? 0} icon={FaDatabase} color={color} />
        <StatCard label="Active" value={stats?.activeRecords ?? 0} icon={FaCheckCircle} color="#10b981" />
        <StatCard label="Pending" value={stats?.pendingCount ?? 0} icon={FaClock} color="#f59e0b" />
        <StatCard label="Failed" value={stats?.failedCount ?? 0} icon={FaExclamationTriangle} color="#ef4444" />
      </div>
    </div>
  );
};

export default DomainSummaryWidget;
