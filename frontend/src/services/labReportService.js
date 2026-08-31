import api from './api';

export const labReportService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/healthcare/labreports', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/healthcare/labreports/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/healthcare/labreports', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/healthcare/labreports/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/healthcare/labreports/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/healthcare/labreports/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/healthcare/labreports/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/healthcare/labreports/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/healthcare/labreports/active');
    return response.data;
  },
};
