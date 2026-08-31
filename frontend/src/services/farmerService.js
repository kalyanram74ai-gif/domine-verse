import api from './api';

export const farmerService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/agriculture/farmers', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/agriculture/farmers/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/agriculture/farmers', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/agriculture/farmers/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/agriculture/farmers/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/agriculture/farmers/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/agriculture/farmers/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/agriculture/farmers/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/agriculture/farmers/active');
    return response.data;
  },
};
