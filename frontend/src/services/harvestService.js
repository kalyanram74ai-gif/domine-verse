import api from './api';

export const harvestService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/agriculture/harvests', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/agriculture/harvests/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/agriculture/harvests', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/agriculture/harvests/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/agriculture/harvests/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/agriculture/harvests/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/agriculture/harvests/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/agriculture/harvests/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/agriculture/harvests/active');
    return response.data;
  },
};
