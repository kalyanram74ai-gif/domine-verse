import api from './api';

export const claimService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/insurance/claims', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/insurance/claims/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/insurance/claims', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/insurance/claims/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/insurance/claims/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/insurance/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/insurance/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
