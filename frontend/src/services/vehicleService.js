import api from './api';

export const vehicleService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/logistics/vehicles', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/logistics/vehicles/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/logistics/vehicles', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/logistics/vehicles/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/logistics/vehicles/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/logistics/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/logistics/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
