import api from './api';

export const hearingService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/legal/hearings', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/legal/hearings/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/legal/hearings', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/legal/hearings/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/legal/hearings/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/legal/hearings/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/legal/hearings/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/legal/hearings/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/legal/hearings/active');
    return response.data;
  },
};
