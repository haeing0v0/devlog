import axios from 'axios';

const client = axios.create({ baseURL: '/api' });

client.interceptors.response.use(response => response.data);

export const getErrorMessage = (error, fallback) => {
  const data = error?.response?.data;

  if (typeof data === 'string') {
    return data || fallback;
  }

  return typeof data?.message === 'string' && data.message
    ? data.message
    : fallback;
};

export default client;
