import api from './api';

export const farmService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/agriculture/farms', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/agriculture/farms/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/agriculture/farms', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/agriculture/farms/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/agriculture/farms/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/agriculture/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/agriculture/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
