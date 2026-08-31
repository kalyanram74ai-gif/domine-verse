import api from './api';

export const expenseService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/fintech/expenses', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/fintech/expenses/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/fintech/expenses', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/fintech/expenses/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/fintech/expenses/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/fintech/expenses/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/fintech/expenses/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/fintech/expenses/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/fintech/expenses/active');
    return response.data;
  },
};
