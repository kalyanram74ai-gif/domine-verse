import api from './api';

export const irrigationService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/agriculture/irrigations', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/agriculture/irrigations/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/agriculture/irrigations', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/agriculture/irrigations/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/agriculture/irrigations/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/agriculture/irrigations/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/agriculture/irrigations/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/agriculture/irrigations/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/agriculture/irrigations/active');
    return response.data;
  },
};
