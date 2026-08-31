import api from './api';

export const firmwareService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/embedded/firmwares', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/embedded/firmwares/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/embedded/firmwares', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/embedded/firmwares/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/embedded/firmwares/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/embedded/firmwares/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/embedded/firmwares/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/embedded/firmwares/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/embedded/firmwares/active');
    return response.data;
  },
};
