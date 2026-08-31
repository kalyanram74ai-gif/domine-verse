import api from './api';

export const tenantService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/proptech/tenants', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/proptech/tenants/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/proptech/tenants', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/proptech/tenants/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/proptech/tenants/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/proptech/tenants/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/proptech/tenants/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/proptech/tenants/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/proptech/tenants/active');
    return response.data;
  },
};
