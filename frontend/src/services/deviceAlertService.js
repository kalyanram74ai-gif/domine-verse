import api from './api';

export const deviceAlertService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/embedded/devicealerts', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/embedded/devicealerts/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/embedded/devicealerts', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/embedded/devicealerts/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/embedded/devicealerts/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/embedded/devicealerts/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/embedded/devicealerts/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/embedded/devicealerts/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/embedded/devicealerts/active');
    return response.data;
  },
};
