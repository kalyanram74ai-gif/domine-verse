import api from './api';

export const legalCaseService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/legal/legalcases', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/legal/legalcases/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/legal/legalcases', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/legal/legalcases/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/legal/legalcases/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/legal/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/legal/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
