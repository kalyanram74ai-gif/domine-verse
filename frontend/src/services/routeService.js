import api from './api';

export const routeService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/logistics/routes', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/logistics/routes/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/logistics/routes', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/logistics/routes/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/logistics/routes/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/logistics/routes/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/logistics/routes/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/logistics/routes/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/logistics/routes/active');
    return response.data;
  },
};
