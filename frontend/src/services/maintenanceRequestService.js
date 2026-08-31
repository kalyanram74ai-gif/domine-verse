import api from './api';

export const maintenanceRequestService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/proptech/maintenancerequests', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/proptech/maintenancerequests/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/proptech/maintenancerequests', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/proptech/maintenancerequests/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/proptech/maintenancerequests/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/proptech/maintenancerequests/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/proptech/maintenancerequests/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/proptech/maintenancerequests/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/proptech/maintenancerequests/active');
    return response.data;
  },
};
