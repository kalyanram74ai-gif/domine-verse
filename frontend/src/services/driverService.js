import api from './api';

export const driverService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/logistics/drivers', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/logistics/drivers/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/logistics/drivers', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/logistics/drivers/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/logistics/drivers/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/logistics/drivers/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/logistics/drivers/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/logistics/drivers/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/logistics/drivers/active');
    return response.data;
  },
};
