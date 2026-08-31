import api from './api';

export const examService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/education/exams', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/education/exams/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/education/exams', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/education/exams/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/education/exams/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/education/exams/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/education/exams/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/education/exams/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/education/exams/active');
    return response.data;
  },
};
