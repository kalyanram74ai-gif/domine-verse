import api from './api';

export const studentService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/education/students', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/education/students/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/education/students', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/education/students/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/education/students/${id}`);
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
