import axios from 'axios';
import { AuthResponse, LoginRequest } from '../types';

const API_BASE_URL = '/api/v1';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

let authToken: string | null = localStorage.getItem('authToken');

export const setAuthToken = (token: string | null) => {
  authToken = token;
  if (token) {
    localStorage.setItem('authToken', token);
  } else {
    localStorage.removeItem('authToken');
  }
};

api.interceptors.request.use((config) => {
  if (authToken) {
    config.headers.Authorization = `Bearer ${authToken}`;
  }
  return config;
});

api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      setAuthToken(null);
      localStorage.removeItem('authUser');
    }
    return Promise.reject(error);
  }
);

export const authAPI = {
  login: (payload: LoginRequest) => api.post<AuthResponse>('/auth/login', payload),
  me: () => api.get<{ username: string; role: string }>('/auth/me'),
};

// Tender API calls
export const tenderAPI = {
  getAllTenders: () => api.get('/tenders'),
  getTenderById: (id: number) => api.get(`/tenders/${id}`),
  createTender: (tender: any) => api.post('/tenders', tender),
  updateTender: (id: number, tender: any) => api.put(`/tenders/${id}`, tender),
  deleteTender: (id: number) => api.delete(`/tenders/${id}`),
  searchByKeyword: (keyword: string) => api.get('/tenders/search/keyword', { params: { keyword } }),
  findByCategory: (category: string) => api.get(`/tenders/category/${category}`),
  findByStatus: (status: string) => api.get(`/tenders/status/${status}`),
};

// Tender Item API calls
export const tenderItemAPI = {
  getItemsByTenderId: (tenderId: number) => api.get(`/tender-items/tender/${tenderId}`),
  getItemById: (id: number) => api.get(`/tender-items/${id}`),
  createItem: (item: any) => api.post('/tender-items', item),
  updateItem: (id: number, item: any) => api.put(`/tender-items/${id}`, item),
  deleteItem: (id: number) => api.delete(`/tender-items/${id}`),
  searchByKeyword: (keyword: string) => api.get('/tender-items/search/keyword', { params: { keyword } }),
  findByCategory: (category: string) => api.get(`/tender-items/category/${category}`),
  findByCategoryOrderedByRate: (category: string) => api.get(`/tender-items/category/${category}/sorted-by-rate`),
  findByRateRange: (minRate: number, maxRate: number) =>
    api.get('/tender-items/rate-range', { params: { minRate, maxRate } }),
};

export default api;

