import api from './api';

export const domainService = {
  getAllDomains: async () => {
    const response = await api.get('/api/domains');
    return response.data;
  },

  getActiveDomains: async () => {
    const response = await api.get('/api/domains/active');
    return response.data;
  },

  getDomainByCode: async (code) => {
    const response = await api.get(`/api/domains/code/${code}`);
    return response.data;
  },
};
