import api from './api';

export const accountService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/fintech/accounts', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/fintech/accounts/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/fintech/accounts', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/fintech/accounts/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/fintech/accounts/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/fintech/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/fintech/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
