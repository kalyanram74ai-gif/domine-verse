import api from './api';

export const appointmentService = {
  getAll: async (params = {}) => {
    const res = await api.get('/api/healthcare/appointments', { params });
    return res.data;
  },
  getById: async (id) => {
    const res = await api.get(`/api/healthcare/appointments/${id}`);
    return res.data;
  },
  create: async (data) => {
    const res = await api.post('/api/healthcare/appointments', data);
    return res.data;
  },
  update: async (id, data) => {
    const res = await api.put(`/api/healthcare/appointments/${id}`, data);
    return res.data;
  },
  remove: async (id) => {
    const res = await api.delete(`/api/healthcare/appointments/${id}`);
    return res.data;
  },
  getStats: async () => {
    const res = await api.get('/api/healthcare/reports/overview');
    return res.data;
  },
  getKpis: async () => {
    const res = await api.get('/api/healthcare/reports/overview/../kpis'.replace('/overview/../kpis', '/kpis'));
    return res.data;
  },
};
