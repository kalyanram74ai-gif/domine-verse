import api from './api';

export const rentalService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/proptech/rentals', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/proptech/rentals/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/proptech/rentals', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/proptech/rentals/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/proptech/rentals/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/proptech/rentals/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/proptech/rentals/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/proptech/rentals/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/proptech/rentals/active');
    return response.data;
  },
};
