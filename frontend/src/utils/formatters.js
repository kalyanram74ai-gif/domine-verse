
export function formatCurrency(value, currency = 'USD') {
  if (value == null || isNaN(value)) return '—';
  return new Intl.NumberFormat('en-US', { style: 'currency', currency }).format(Number(value));
}

export function formatNumber(value) {
  if (value == null || isNaN(value)) return '—';
  return new Intl.NumberFormat('en-US').format(Number(value));
}

export function formatDate(value) {
  if (!value) return '—';
  const d = new Date(value);
  if (isNaN(d.getTime())) return '—';
  return d.toLocaleDateString('en-US', { year: 'numeric', month: 'short', day: 'numeric' });
}

export function formatDateTime(value) {
  if (!value) return '—';
  const d = new Date(value);
  if (isNaN(d.getTime())) return '—';
  return d.toLocaleString('en-US', { year: 'numeric', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit' });
}

export function formatRelative(value) {
  if (!value) return '';
  const d = new Date(value);
  const mins = Math.floor((Date.now() - d.getTime()) / 60000);
  if (mins < 1) return 'just now';
  if (mins < 60) return mins + 'm ago';
  const hours = Math.floor(mins / 60);
  if (hours < 24) return hours + 'h ago';
  const days = Math.floor(hours / 24);
  if (days < 30) return days + 'd ago';
  return formatDate(value);
}

export function formatPercent(value, digits = 1) {
  if (value == null || isNaN(value)) return '—';
  return Number(value).toFixed(digits) + '%';
}

export function truncate(str, len = 50) {
  if (!str) return '';
  return str.length <= len ? str : str.slice(0, len) + '…';
}

export function capitalize(str) {
  if (!str) return '';
  return str.charAt(0).toUpperCase() + str.slice(1).toLowerCase();
}

export function statusColor(status) {
  const s = (status || '').toUpperCase();
  if (['ACTIVE', 'COMPLETED', 'PAID', 'DELIVERED', 'APPROVED', 'ONLINE'].includes(s)) return 'green';
  if (['PENDING', 'PROCESSING', 'SCHEDULED', 'UNDER_REVIEW'].includes(s)) return 'yellow';
  if (['FAILED', 'CANCELLED', 'REJECTED', 'CRITICAL', 'OFFLINE'].includes(s)) return 'red';
  return 'gray';
}
