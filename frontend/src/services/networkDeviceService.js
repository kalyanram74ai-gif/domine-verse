import api from './api';

export const networkDeviceService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/networking/networkdevices', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/networking/networkdevices/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/networking/networkdevices', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/networking/networkdevices/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/networking/networkdevices/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/networking/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/networking/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
