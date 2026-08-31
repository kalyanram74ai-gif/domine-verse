import api from './api';

export const fraudAlertService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/fintech/fraudalerts', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/fintech/fraudalerts/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/fintech/fraudalerts', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/fintech/fraudalerts/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/fintech/fraudalerts/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/fintech/fraudalerts/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/fintech/fraudalerts/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/fintech/fraudalerts/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/fintech/fraudalerts/active');
    return response.data;
  },
};
