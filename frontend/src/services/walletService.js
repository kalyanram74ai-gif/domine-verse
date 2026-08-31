import api from './api';

export const walletService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/fintech/wallets', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/fintech/wallets/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/fintech/wallets', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/fintech/wallets/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/fintech/wallets/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/fintech/wallets/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/fintech/wallets/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/fintech/wallets/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/fintech/wallets/active');
    return response.data;
  },
};
