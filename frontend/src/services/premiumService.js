import api from './api';

export const premiumService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/insurance/premiums', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/insurance/premiums/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/insurance/premiums', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/insurance/premiums/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/insurance/premiums/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/insurance/premiums/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/insurance/premiums/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/insurance/premiums/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/insurance/premiums/active');
    return response.data;
  },
};
