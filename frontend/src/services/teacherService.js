import api from './api';

export const teacherService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/education/teachers', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/education/teachers/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/education/teachers', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/education/teachers/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/education/teachers/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/education/teachers/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/education/teachers/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/education/teachers/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/education/teachers/active');
    return response.data;
  },
};
