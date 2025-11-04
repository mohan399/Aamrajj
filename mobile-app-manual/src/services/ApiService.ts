import axios, { AxiosInstance, AxiosResponse } from 'axios';
import AsyncStorage from '@react-native-async-storage/async-storage';
import {
  ApiResponse,
  LoginRequest,
  SignupRequest,
  AuthResponse,
  Product,
  CartItem,
  AddToCartRequest,
  CartSummary,
} from '../types';

// API Configuration
const API_BASE_URL = 'http://localhost:8080/api'; // Update this to your backend URL
const STORAGE_KEYS = {
  ACCESS_TOKEN: 'access_token',
  REFRESH_TOKEN: 'refresh_token',
  USER_DATA: 'user_data',
};

class ApiService {
  private api: AxiosInstance;

  constructor() {
    this.api = axios.create({
      baseURL: API_BASE_URL,
      timeout: 10000,
      headers: {
        'Content-Type': 'application/json',
      },
    });

    this.setupInterceptors();
  }

  private setupInterceptors() {
    // Request interceptor to add auth token
    this.api.interceptors.request.use(
      async (config) => {
        const token = await AsyncStorage.getItem(STORAGE_KEYS.ACCESS_TOKEN);
        if (token) {
          config.headers.Authorization = `Bearer ${token}`;
        }
        return config;
      },
      (error) => {
        return Promise.reject(error);
      }
    );

    // Response interceptor to handle token refresh
    this.api.interceptors.response.use(
      (response) => response,
      async (error) => {
        const originalRequest = error.config;

        if (error.response?.status === 401 && !originalRequest._retry) {
          originalRequest._retry = true;

          try {
            const refreshToken = await AsyncStorage.getItem(STORAGE_KEYS.REFRESH_TOKEN);
            if (refreshToken) {
              const response = await this.refreshToken(refreshToken);
              const { accessToken } = response.data;
              
              await AsyncStorage.setItem(STORAGE_KEYS.ACCESS_TOKEN, accessToken);
              originalRequest.headers.Authorization = `Bearer ${accessToken}`;
              
              return this.api(originalRequest);
            }
          } catch (refreshError) {
            // Refresh failed, logout user
            await this.logout();
            // Navigate to login screen (you might want to use navigation service here)
          }
        }

        return Promise.reject(error);
      }
    );
  }

  // Authentication APIs
  async login(credentials: LoginRequest): Promise<AxiosResponse<ApiResponse<AuthResponse>>> {
    return this.api.post('/auth/login', credentials);
  }

  async register(userData: SignupRequest): Promise<AxiosResponse<ApiResponse<string>>> {
    return this.api.post('/auth/signup', userData);
  }

  async refreshToken(refreshToken: string): Promise<AxiosResponse<ApiResponse<AuthResponse>>> {
    return this.api.post('/auth/refresh-token', null, {
      params: { refreshToken }
    });
  }

  async logout() {
    await AsyncStorage.multiRemove([
      STORAGE_KEYS.ACCESS_TOKEN,
      STORAGE_KEYS.REFRESH_TOKEN,
      STORAGE_KEYS.USER_DATA,
    ]);
  }

  // Product APIs
  async getProducts(params?: {
    page?: number;
    size?: number;
    sortBy?: string;
    sortDir?: string;
  }): Promise<AxiosResponse<ApiResponse<Product[]>>> {
    return this.api.get('/customer/products', { params });
  }

  async getProduct(id: number): Promise<AxiosResponse<ApiResponse<Product>>> {
    return this.api.get(`/customer/products/${id}`);
  }

  async searchProducts(query: string, params?: {
    page?: number;
    size?: number;
    sortBy?: string;
    sortDir?: string;
  }): Promise<AxiosResponse<ApiResponse<Product[]>>> {
    return this.api.get('/customer/products/search', {
      params: { query, ...params }
    });
  }

  async getFeaturedProducts(): Promise<AxiosResponse<ApiResponse<Product[]>>> {
    return this.api.get('/customer/products/featured');
  }

  async getPremiumProducts(): Promise<AxiosResponse<ApiResponse<Product[]>>> {
    return this.api.get('/customer/products/premium');
  }

  async getOrganicProducts(): Promise<AxiosResponse<ApiResponse<Product[]>>> {
    return this.api.get('/customer/products/organic');
  }

  async getProductsByVariety(variety: string): Promise<AxiosResponse<ApiResponse<Product[]>>> {
    return this.api.get(`/customer/products/variety/${variety}`);
  }

  async getFilteredProducts(filters: {
    variety?: string;
    isPremium?: boolean;
    isOrganic?: boolean;
    minPrice?: number;
    maxPrice?: number;
    page?: number;
    size?: number;
    sortBy?: string;
    sortDir?: string;
  }): Promise<AxiosResponse<ApiResponse<Product[]>>> {
    return this.api.get('/customer/products/filter', { params: filters });
  }

  async getVarieties(): Promise<AxiosResponse<ApiResponse<string[]>>> {
    return this.api.get('/customer/products/varieties');
  }

  async getPriceRange(): Promise<AxiosResponse<ApiResponse<{ minPrice: number; maxPrice: number }>>> {
    return this.api.get('/customer/products/price-range');
  }

  // Cart APIs
  async addToCart(item: AddToCartRequest): Promise<AxiosResponse<ApiResponse<CartItem>>> {
    return this.api.post('/customer/cart/add', item);
  }

  async updateCartItem(cartItemId: number, quantity: number): Promise<AxiosResponse<ApiResponse<CartItem>>> {
    return this.api.put(`/customer/cart/update/${cartItemId}`, null, {
      params: { quantity }
    });
  }

  async removeFromCart(cartItemId: number): Promise<AxiosResponse<ApiResponse<string>>> {
    return this.api.delete(`/customer/cart/remove/${cartItemId}`);
  }

  async getCart(): Promise<AxiosResponse<ApiResponse<CartItem[]>>> {
    return this.api.get('/customer/cart');
  }

  async getCartSummary(): Promise<AxiosResponse<ApiResponse<CartSummary>>> {
    return this.api.get('/customer/cart/summary');
  }

  async clearCart(): Promise<AxiosResponse<ApiResponse<string>>> {
    return this.api.delete('/customer/cart/clear');
  }

  async checkProductInCart(productId: number): Promise<AxiosResponse<ApiResponse<boolean>>> {
    return this.api.get(`/customer/cart/check/${productId}`);
  }

  // Helper methods for storage
  async saveAuthData(authResponse: AuthResponse) {
    await AsyncStorage.multiSet([
      [STORAGE_KEYS.ACCESS_TOKEN, authResponse.accessToken],
      [STORAGE_KEYS.REFRESH_TOKEN, authResponse.refreshToken],
      [STORAGE_KEYS.USER_DATA, JSON.stringify({
        userId: authResponse.userId,
        email: authResponse.email,
        firstName: authResponse.firstName,
        lastName: authResponse.lastName,
        userRole: authResponse.userRole,
      })],
    ]);
  }

  async getStoredAuthData() {
    const [accessToken, refreshToken, userData] = await AsyncStorage.multiGet([
      STORAGE_KEYS.ACCESS_TOKEN,
      STORAGE_KEYS.REFRESH_TOKEN,
      STORAGE_KEYS.USER_DATA,
    ]);

    return {
      accessToken: accessToken[1],
      refreshToken: refreshToken[1],
      userData: userData[1] ? JSON.parse(userData[1]) : null,
    };
  }

  async isAuthenticated(): Promise<boolean> {
    const token = await AsyncStorage.getItem(STORAGE_KEYS.ACCESS_TOKEN);
    return !!token;
  }
}

export default new ApiService();