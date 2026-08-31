import { formatRelative } from '../../utils/formatters';

const RecentActivityWidget = ({ items = [], title = 'Recent Activity' }) => {
  return (
    <div className="card">
      <h3 style={{ margin: '0 0 1rem', fontSize: '1rem' }}>{title}</h3>
      {items.length === 0 ? (
        <p style={{ color: '#94a3b8', fontSize: '0.875rem', margin: 0 }}>No recent activity</p>
      ) : (
        <ul style={{ listStyle: 'none', margin: 0, padding: 0 }}>
          {items.map((item, i) => (
            <li key={item.id || i} style={{
              padding: '0.65rem 0',
              borderBottom: i < items.length - 1 ? '1px solid #f1f5f9' : 'none',
              display: 'flex',
              justifyContent: 'space-between',
              gap: '1rem',
            }}>
              <div>
                <div style={{ fontSize: '0.875rem', fontWeight: 500, color: '#0f172a' }}>{item.title || item.action || 'Activity'}</div>
                <div style={{ fontSize: '0.75rem', color: '#64748b' }}>{item.description || item.details || ''}</div>
              </div>
              <span style={{ fontSize: '0.75rem', color: '#94a3b8', whiteSpace: 'nowrap' }}>
                {formatRelative(item.createdAt || item.timestamp)}
              </span>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
};

export default RecentActivityWidget;
