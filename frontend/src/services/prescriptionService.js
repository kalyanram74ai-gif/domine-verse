import api from './api';

export const prescriptionService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/healthcare/prescriptions', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/healthcare/prescriptions/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/healthcare/prescriptions', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/healthcare/prescriptions/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/healthcare/prescriptions/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/healthcare/prescriptions/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/healthcare/prescriptions/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/healthcare/prescriptions/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/healthcare/prescriptions/active');
    return response.data;
  },
};
