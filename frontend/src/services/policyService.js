import api from './api';

export const policyService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/insurance/policies', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/insurance/policies/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/insurance/policies', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/insurance/policies/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/insurance/policies/${id}`);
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
