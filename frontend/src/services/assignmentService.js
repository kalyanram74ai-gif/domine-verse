import api from './api';

export const assignmentService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/education/assignments', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/education/assignments/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/education/assignments', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/education/assignments/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/education/assignments/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/education/assignments/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/education/assignments/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/education/assignments/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/education/assignments/active');
    return response.data;
  },
};
