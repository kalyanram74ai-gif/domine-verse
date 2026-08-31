import api from './api';

export const cropService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/agriculture/crops', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/agriculture/crops/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/agriculture/crops', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/agriculture/crops/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/agriculture/crops/${id}`);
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
