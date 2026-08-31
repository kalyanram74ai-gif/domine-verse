import './EmptyState.css';

const EmptyState = ({ title = 'No data', description, action, icon: Icon }) => (
  <div className="empty-state">
    {Icon && <div className="empty-state-icon"><Icon /></div>}
    <h3>{title}</h3>
    {description && <p>{description}</p>}
    {action && <div className="empty-state-action">{action}</div>}
  </div>
);

export default EmptyState;
