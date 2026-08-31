import { useState, useEffect } from 'react';
import PageHeader from '../components/common/PageHeader';
import StatCard from '../components/common/StatCard';
import { FaChartBar, FaUsers, FaGlobe, FaFileAlt } from 'react-icons/fa';
import { dashboardService } from '../services/dashboardService';
import './ReportsPage.css';

const ReportsPage = () => {
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);
  const [period, setPeriod] = useState('MONTH');

  useEffect(() => {
    dashboardService.getStats().then((res) => {
      if (res.success) setStats(res.data);
    }).catch(() => {}).finally(() => setLoading(false));
  }, [period]);

  return (
    <div className="reports-page">
      <PageHeader
        title="Reports & Analytics"
        subtitle="Cross-domain platform reports"
        actions={
          <select value={period} onChange={(e) => setPeriod(e.target.value)} className="period-select">
            <option value="WEEK">This Week</option>
            <option value="MONTH">This Month</option>
            <option value="QUARTER">This Quarter</option>
            <option value="YEAR">This Year</option>
          </select>
        }
      />
      {loading ? (
        <div className="reports-loading"><div className="spinner" /><p>Loading reports...</p></div>
      ) : (
        <>
          <div className="reports-stats">
            <StatCard label="Total Users" value={stats?.totalUsers ?? 0} icon={FaUsers} color="#3b82f6" />
            <StatCard label="Active Domains" value={stats?.activeDomains ?? 0} icon={FaGlobe} color="#8b5cf6" />
            <StatCard label="Active Users" value={stats?.activeUsers ?? 0} icon={FaChartBar} color="#10b981" />
            <StatCard label="Reports Generated" value="—" icon={FaFileAlt} color="#f59e0b" />
          </div>
          <div className="reports-sections">
            <div className="report-card">
              <h3>Domain Activity</h3>
              <p>Detailed domain-level reports will appear here as modules accumulate transactional data.</p>
              <ul>
                <li>FinTech — transactions, revenue, fraud alerts</li>
                <li>Healthcare — appointments, billing, lab volume</li>
                <li>Cybersecurity — threats, incidents, risk scores</li>
                <li>Logistics — shipments, delivery rates, fleet utilization</li>
                <li>Education — enrollment, attendance, exam results</li>
              </ul>
            </div>
            <div className="report-card">
              <h3>Export Options</h3>
              <p>Export platform data for offline analysis.</p>
              <div className="export-btns">
                <button className="export-btn">Export CSV</button>
                <button className="export-btn">Export PDF</button>
                <button className="export-btn">Export Excel</button>
              </div>
            </div>
          </div>
        </>
      )}
    </div>
  );
};

export default ReportsPage;
