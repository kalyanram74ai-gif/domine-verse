import api from './api';

export const budgetService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/fintech/budgets', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/fintech/budgets/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/fintech/budgets', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/fintech/budgets/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/fintech/budgets/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/fintech/budgets/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/fintech/budgets/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/fintech/budgets/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/fintech/budgets/active');
    return response.data;
  },
};
