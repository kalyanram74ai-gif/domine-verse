import './StatCard.css';

const StatCard = ({ label, value, icon: Icon, color = '#3b82f6', trend, trendUp, subtitle }) => (
  <div className="stat-card-v2">
    <div className="stat-card-v2-icon" style={{ background: `${color}15`, color }}>
      {Icon && <Icon />}
    </div>
    <div className="stat-card-v2-body">
      <span className="stat-card-v2-value">{value ?? '—'}</span>
      <span className="stat-card-v2-label">{label}</span>
      {subtitle && <span className="stat-card-v2-sub">{subtitle}</span>}
      {trend != null && (
        <span className={`stat-card-v2-trend ${trendUp ? 'up' : 'down'}`}>
          {trendUp ? '↑' : '↓'} {trend}
        </span>
      )}
    </div>
  </div>
);

export default StatCard;
