import api from './api';

export const insuranceCustomerService = {
  getAll: async (params = {}) => {
    const response = await api.get('/api/insurance/insurancecustomers', { params });
    return response.data;
  },
  getById: async (id) => {
    const response = await api.get(`/api/insurance/insurancecustomers/${id}`);
    return response.data;
  },
  create: async (payload) => {
    const response = await api.post('/api/insurance/insurancecustomers', payload);
    return response.data;
  },
  update: async (id, payload) => {
    const response = await api.put(`/api/insurance/insurancecustomers/${id}`, payload);
    return response.data;
  },
  remove: async (id) => {
    const response = await api.delete(`/api/insurance/insurancecustomers/${id}`);
    return response.data;
  },
  activate: async (id) => {
    const response = await api.post(`/api/insurance/insurancecustomers/${id}/activate`);
    return response.data;
  },
  deactivate: async (id) => {
    const response = await api.post(`/api/insurance/insurancecustomers/${id}/deactivate`);
    return response.data;
  },
  bulkCreate: async (items) => {
    const response = await api.post('/api/insurance/insurancecustomers/bulk', items);
    return response.data;
  },
  listActive: async () => {
    const response = await api.get('/api/insurance/insurancecustomers/active');
    return response.data;
  },
};
