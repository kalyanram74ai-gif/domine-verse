import api from './api';

export const legalTaskService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/legal/legaltasks', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/legal/legaltasks/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/legal/legaltasks', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/legal/legaltasks/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/legal/legaltasks/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/legal/legaltasks/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/legal/legaltasks/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/legal/legaltasks/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/legal/legaltasks/active');
    return response.data;
  },
};
