import api from './api';

export const courseService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/education/courses', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/education/courses/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/education/courses', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/education/courses/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/education/courses/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/education/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/education/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
