import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import ApiService from '../../services/ApiService';
import { Product } from '../../types';

interface ProductState {
  products: Product[];
  featuredProducts: Product[];
  premiumProducts: Product[];
  organicProducts: Product[];
  varieties: string[];
  priceRange: { minPrice: number; maxPrice: number } | null;
  searchResults: Product[];
  isLoading: boolean;
  error: string | null;
  pagination: {
    currentPage: number;
    totalPages: number;
    hasNextPage: boolean;
  };
}

const initialState: ProductState = {
  products: [],
  featuredProducts: [],
  premiumProducts: [],
  organicProducts: [],
  varieties: [],
  priceRange: null,
  searchResults: [],
  isLoading: false,
  error: null,
  pagination: {
    currentPage: 0,
    totalPages: 0,
    hasNextPage: false,
  },
};

// Async thunks
export const fetchProducts = createAsyncThunk(
  'products/fetchAll',
  async (params?: { page?: number; size?: number; sortBy?: string; sortDir?: string }, { rejectWithValue }) => {
    try {
      const response = await ApiService.getProducts(params);
      if (response.data.success) {
        return response.data.data;
      } else {
        return rejectWithValue(response.data.message);
      }
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch products');
    }
  }
);

export const fetchFeaturedProducts = createAsyncThunk(
  'products/fetchFeatured',
  async (_, { rejectWithValue }) => {
    try {
      const response = await ApiService.getFeaturedProducts();
      if (response.data.success) {
        return response.data.data;
      } else {
        return rejectWithValue(response.data.message);
      }
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch featured products');
    }
  }
);

export const fetchPremiumProducts = createAsyncThunk(
  'products/fetchPremium',
  async (_, { rejectWithValue }) => {
    try {
      const response = await ApiService.getPremiumProducts();
      if (response.data.success) {
        return response.data.data;
      } else {
        return rejectWithValue(response.data.message);
      }
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch premium products');
    }
  }
);

export const fetchOrganicProducts = createAsyncThunk(
  'products/fetchOrganic',
  async (_, { rejectWithValue }) => {
    try {
      const response = await ApiService.getOrganicProducts();
      if (response.data.success) {
        return response.data.data;
      } else {
        return rejectWithValue(response.data.message);
      }
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch organic products');
    }
  }
);

export const searchProducts = createAsyncThunk(
  'products/search',
  async ({ query, params }: { query: string; params?: any }, { rejectWithValue }) => {
    try {
      const response = await ApiService.searchProducts(query, params);
      if (response.data.success) {
        return response.data.data;
      } else {
        return rejectWithValue(response.data.message);
      }
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Search failed');
    }
  }
);

export const fetchVarieties = createAsyncThunk(
  'products/fetchVarieties',
  async (_, { rejectWithValue }) => {
    try {
      const response = await ApiService.getVarieties();
      if (response.data.success) {
        return response.data.data;
      } else {
        return rejectWithValue(response.data.message);
      }
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch varieties');
    }
  }
);

export const fetchPriceRange = createAsyncThunk(
  'products/fetchPriceRange',
  async (_, { rejectWithValue }) => {
    try {
      const response = await ApiService.getPriceRange();
      if (response.data.success) {
        return response.data.data;
      } else {
        return rejectWithValue(response.data.message);
      }
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch price range');
    }
  }
);

export const fetchFilteredProducts = createAsyncThunk(
  'products/fetchFiltered',
  async (filters: any, { rejectWithValue }) => {
    try {
      const response = await ApiService.getFilteredProducts(filters);
      if (response.data.success) {
        return response.data.data;
      } else {
        return rejectWithValue(response.data.message);
      }
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch filtered products');
    }
  }
);

const productSlice = createSlice({
  name: 'products',
  initialState,
  reducers: {
    clearProductError: (state) => {
      state.error = null;
    },
    clearSearchResults: (state) => {
      state.searchResults = [];
    },
    resetProducts: (state) => {
      state.products = [];
      state.searchResults = [];
      state.error = null;
    },
  },
  extraReducers: (builder) => {
    // Fetch Products
    builder
      .addCase(fetchProducts.pending, (state) => {
        state.isLoading = true;
        state.error = null;
      })
      .addCase(fetchProducts.fulfilled, (state, action) => {
        state.isLoading = false;
        state.products = action.payload;
        state.error = null;
      })
      .addCase(fetchProducts.rejected, (state, action) => {
        state.isLoading = false;
        state.error = action.payload as string;
      });

    // Fetch Featured Products
    builder
      .addCase(fetchFeaturedProducts.fulfilled, (state, action) => {
        state.featuredProducts = action.payload;
      });

    // Fetch Premium Products
    builder
      .addCase(fetchPremiumProducts.fulfilled, (state, action) => {
        state.premiumProducts = action.payload;
      });

    // Fetch Organic Products
    builder
      .addCase(fetchOrganicProducts.fulfilled, (state, action) => {
        state.organicProducts = action.payload;
      });

    // Search Products
    builder
      .addCase(searchProducts.pending, (state) => {
        state.isLoading = true;
      })
      .addCase(searchProducts.fulfilled, (state, action) => {
        state.isLoading = false;
        state.searchResults = action.payload;
        state.error = null;
      })
      .addCase(searchProducts.rejected, (state, action) => {
        state.isLoading = false;
        state.error = action.payload as string;
      });

    // Fetch Varieties
    builder
      .addCase(fetchVarieties.fulfilled, (state, action) => {
        state.varieties = action.payload;
      });

    // Fetch Price Range
    builder
      .addCase(fetchPriceRange.fulfilled, (state, action) => {
        state.priceRange = action.payload;
      });

    // Fetch Filtered Products
    builder
      .addCase(fetchFilteredProducts.pending, (state) => {
        state.isLoading = true;
      })
      .addCase(fetchFilteredProducts.fulfilled, (state, action) => {
        state.isLoading = false;
        state.products = action.payload;
        state.error = null;
      })
      .addCase(fetchFilteredProducts.rejected, (state, action) => {
        state.isLoading = false;
        state.error = action.payload as string;
      });
  },
});

export const { clearProductError, clearSearchResults, resetProducts } = productSlice.actions;
export default productSlice.reducer;