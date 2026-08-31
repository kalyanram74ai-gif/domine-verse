import './StatusBadge.css';

const STATUS_COLORS = {
  ACTIVE: 'green', COMPLETED: 'green', PAID: 'green', DELIVERED: 'green', APPROVED: 'green', ONLINE: 'green',
  PENDING: 'yellow', PROCESSING: 'yellow', SCHEDULED: 'yellow', UNDER_REVIEW: 'yellow', IN_PROGRESS: 'blue',
  FAILED: 'red', CANCELLED: 'red', REJECTED: 'red', CRITICAL: 'red', OFFLINE: 'gray',
  OPEN: 'blue', HIGH: 'orange', MEDIUM: 'yellow', LOW: 'gray', INFO: 'blue',
};

const StatusBadge = ({ status, label }) => {
  const color = STATUS_COLORS[(status || '').toUpperCase()] || 'gray';
  return <span className={`status-badge-v2 status-${color}`}>{label || status || 'N/A'}</span>;
};

export default StatusBadge;
