import { useEffect, useState } from 'react';
import api from '../../services/api';
import './DomainPage.css';

const endpoints = {
  fintech: '/api/fintech/accounts',
  healthcare: '/api/healthcare/patients',
  cybersecurity: '/api/cybersecurity/threats',
  networking: '/api/networking/networkdevices',
  embedded: '/api/embedded/embeddeddevices',
  logistics: '/api/logistics/shipments',
  education: '/api/education/students',
  agriculture: '/api/agriculture/farms',
  legal: '/api/legal/legalcases',
  insurance: '/api/insurance/policies',
  proptech: '/api/proptech/properties',
};

const CybersecurityPage = () => {
  const [data, setData] = useState([]);
  const [loading, setLoading] = useState(true);
  const [page, setPage] = useState(0);
  const [total, setTotal] = useState(0);
  const [error, setError] = useState('');

  useEffect(() => {
    const load = async () => {
      setLoading(true);
      setError('');
      try {
        const res = await api.get(endpoints['cybersecurity'] || '/api/domains', { params: { page, size: 10 } });
        if (res.data?.success) {
          const payload = res.data.data;
          setData(payload?.content || payload || []);
          setTotal(payload?.totalElements || 0);
        }
      } catch (err) {
        setError(err.response?.data?.message || 'Failed to load data. Backend may not have seed data yet.');
        setData([]);
      } finally {
        setLoading(false);
      }
    };
    load();
  }, [page]);

  return (
    <div className="domain-page">
      <div className="domain-header" style={{ borderLeftColor: '#8B5CF6' }}>
        <h1>Cybersecurity Management</h1>
        <p>Specialised Cybersecurity module — manage records, workflows and analytics</p>
      </div>

      <div className="domain-stats">
        <div className="domain-stat-card">
          <span className="stat-num">{total}</span>
          <span className="stat-lbl">Total Records</span>
        </div>
        <div className="domain-stat-card">
          <span className="stat-num">{data.length}</span>
          <span className="stat-lbl">On This Page</span>
        </div>
        <div className="domain-stat-card">
          <span className="stat-num" style={{ color: '#8B5CF6' }}>Active</span>
          <span className="stat-lbl">Module Status</span>
        </div>
      </div>

      {error && <div className="domain-error">{error}</div>}

      <div className="domain-table-card">
        {loading ? (
          <div className="domain-loading"><div className="spinner" /><p>Loading...</p></div>
        ) : (
          <>
            <table className="domain-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Details</th>
                  <th>Status</th>
                  <th>Created</th>
                </tr>
              </thead>
              <tbody>
                {data.length === 0 ? (
                  <tr><td colSpan={4} className="empty">No records found. Create data via API.</td></tr>
                ) : (
                  data.map((row) => (
                    <tr key={row.id}>
                      <td>{row.id}</td>
                      <td>{row.name || row.title || row.accountName || row.firstName || row.trackingNumber || row.policyNumber || row.propertyCode || row.deviceCode || row.hostname || JSON.stringify(row).slice(0, 60)}</td>
                      <td><span className="badge">{row.status || 'ACTIVE'}</span></td>
                      <td>{row.createdAt ? new Date(row.createdAt).toLocaleDateString() : '—'}</td>
                    </tr>
                  ))
                )}
              </tbody>
            </table>
            <div className="domain-pagination">
              <button disabled={page === 0} onClick={() => setPage(p => p - 1)}>Previous</button>
              <span>Page {page + 1}</span>
              <button disabled={data.length < 10} onClick={() => setPage(p => p + 1)}>Next</button>
            </div>
          </>
        )}
      </div>
    </div>
  );
};

export default CybersecurityPage;
