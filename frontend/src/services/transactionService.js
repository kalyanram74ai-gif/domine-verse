import api from './api';

export const transactionService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/fintech/transactions', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/fintech/transactions/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/fintech/transactions', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/fintech/transactions/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/fintech/transactions/${id}`);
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
