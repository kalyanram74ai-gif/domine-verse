import api from './api';

export const sensorDataService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/embedded/sensordatas', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/embedded/sensordatas/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/embedded/sensordatas', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/embedded/sensordatas/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/embedded/sensordatas/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/embedded/sensordatas/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/embedded/sensordatas/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/embedded/sensordatas/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/embedded/sensordatas/active');
    return response.data;
  },
};
