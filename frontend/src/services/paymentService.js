import api from './api';

export const paymentService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/fintech/payments', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/fintech/payments/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/fintech/payments', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/fintech/payments/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/fintech/payments/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/fintech/payments/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/fintech/payments/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/fintech/payments/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/fintech/payments/active');
    return response.data;
  },
};
