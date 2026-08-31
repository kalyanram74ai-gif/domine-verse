import api from './api';

export const propertyService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/proptech/properties', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/proptech/properties/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/proptech/properties', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/proptech/properties/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/proptech/properties/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/proptech/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/proptech/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
