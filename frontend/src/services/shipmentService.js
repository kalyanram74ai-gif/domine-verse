import api from './api';

export const shipmentService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/logistics/shipments', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/logistics/shipments/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/logistics/shipments', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/logistics/shipments/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/logistics/shipments/${id}`);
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
