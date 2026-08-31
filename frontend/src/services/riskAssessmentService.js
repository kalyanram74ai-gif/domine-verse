import api from './api';

export const riskAssessmentService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/cybersecurity/riskassessments', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/cybersecurity/riskassessments/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/cybersecurity/riskassessments', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/cybersecurity/riskassessments/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/cybersecurity/riskassessments/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/cybersecurity/riskassessments/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/cybersecurity/riskassessments/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/cybersecurity/riskassessments/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/cybersecurity/riskassessments/active');
    return response.data;
  },
};
