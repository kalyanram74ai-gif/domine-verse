import api from './api';

export const warehouseService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/logistics/warehouses', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/logistics/warehouses/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/logistics/warehouses', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/logistics/warehouses/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/logistics/warehouses/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/logistics/warehouses/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/logistics/warehouses/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/logistics/warehouses/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/logistics/warehouses/active');
    return response.data;
  },
};
