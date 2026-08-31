
export const API_BASE = import.meta.env.VITE_API_URL || 'http://localhost:8080';

export const ROLES = {
  SUPER_ADMIN: 'SUPER_ADMIN',
  PLATFORM_ADMIN: 'PLATFORM_ADMIN',
  DOMAIN_MANAGER: 'DOMAIN_MANAGER',
  DOMAIN_SPECIALIST: 'DOMAIN_SPECIALIST',
  ANALYST: 'ANALYST',
  MANAGER: 'MANAGER',
  EMPLOYEE: 'EMPLOYEE',
  CUSTOMER: 'CUSTOMER',
  VIEWER: 'VIEWER',
};

export const DOMAINS = [
  { code: 'FINTECH', name: 'FinTech', path: '/fintech', color: '#10B981' },
  { code: 'HEALTHCARE', name: 'Healthcare', path: '/healthcare', color: '#EF4444' },
  { code: 'CYBERSECURITY', name: 'Cybersecurity', path: '/cybersecurity', color: '#8B5CF6' },
  { code: 'NETWORKING', name: 'Networking', path: '/networking', color: '#3B82F6' },
  { code: 'EMBEDDED', name: 'Embedded', path: '/embedded', color: '#F59E0B' },
  { code: 'LOGISTICS', name: 'Logistics', path: '/logistics', color: '#06B6D4' },
  { code: 'EDUCATION', name: 'Education', path: '/education', color: '#EC4899' },
  { code: 'AGRICULTURE', name: 'Agriculture', path: '/agriculture', color: '#22C55E' },
  { code: 'LEGAL', name: 'LegalTech', path: '/legal', color: '#6366F1' },
  { code: 'INSURANCE', name: 'InsurTech', path: '/insurance', color: '#14B8A6' },
  { code: 'PROPTECH', name: 'PropTech', path: '/proptech', color: '#F97316' },
];

export const PAGE_SIZES = [10, 20, 50, 100];
export const DEFAULT_PAGE_SIZE = 10;

export const STATUS_OPTIONS = {
  general: ['ACTIVE', 'INACTIVE', 'PENDING', 'COMPLETED', 'CANCELLED'],
  transaction: ['PENDING', 'PROCESSING', 'COMPLETED', 'FAILED', 'CANCELLED', 'REVERSED', 'ON_HOLD'],
  shipment: ['PENDING', 'PROCESSING', 'IN_TRANSIT', 'OUT_FOR_DELIVERY', 'DELIVERED', 'CANCELLED', 'RETURNED'],
  claim: ['SUBMITTED', 'UNDER_REVIEW', 'APPROVED', 'REJECTED', 'PAID', 'CLOSED'],
  threat: ['LOW', 'MEDIUM', 'HIGH', 'CRITICAL'],
  appointment: ['SCHEDULED', 'CONFIRMED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED', 'NO_SHOW'],
};

export const DATE_FORMAT = 'yyyy-MM-dd';
export const DATETIME_FORMAT = 'yyyy-MM-dd HH:mm';
