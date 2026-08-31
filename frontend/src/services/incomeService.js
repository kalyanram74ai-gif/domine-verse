import api from './api';

export const incomeService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/fintech/incomes', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/fintech/incomes/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/fintech/incomes', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/fintech/incomes/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/fintech/incomes/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/fintech/incomes/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/fintech/incomes/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/fintech/incomes/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/fintech/incomes/active');
    return response.data;
  },
};
