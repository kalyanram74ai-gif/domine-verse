import api from './api';

export const attendanceService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/education/attendances', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/education/attendances/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/education/attendances', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/education/attendances/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/education/attendances/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/education/attendances/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/education/attendances/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/education/attendances/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/education/attendances/active');
    return response.data;
  },
};
