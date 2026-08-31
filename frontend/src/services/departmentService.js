import api from './api';

export const departmentService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/healthcare/departments', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/healthcare/departments/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/healthcare/departments', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/healthcare/departments/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/healthcare/departments/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/healthcare/departments/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/healthcare/departments/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/healthcare/departments/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/healthcare/departments/active');
    return response.data;
  },
};
