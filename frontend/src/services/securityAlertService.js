import api from './api';

export const securityAlertService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/cybersecurity/securityalerts', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/cybersecurity/securityalerts/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/cybersecurity/securityalerts', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/cybersecurity/securityalerts/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/cybersecurity/securityalerts/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/cybersecurity/securityalerts/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/cybersecurity/securityalerts/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/cybersecurity/securityalerts/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/cybersecurity/securityalerts/active');
    return response.data;
  },
};
