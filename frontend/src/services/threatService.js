import api from './api';

export const threatService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/cybersecurity/threats', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/cybersecurity/threats/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/cybersecurity/threats', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/cybersecurity/threats/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/cybersecurity/threats/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/cybersecurity/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/cybersecurity/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
