import api from './api';

export const embeddedDeviceService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/embedded/embeddeddevices', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/embedded/embeddeddevices/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/embedded/embeddeddevices', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/embedded/embeddeddevices/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/embedded/embeddeddevices/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/embedded/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/embedded/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
