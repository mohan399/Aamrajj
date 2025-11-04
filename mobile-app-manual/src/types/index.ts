// API Response Types
export interface ApiResponse<T = any> {
  success: boolean;
  message: string;
  data?: T;
}

// Authentication Types
export interface LoginRequest {
  emailOrPhone: string;
  password: string;
}

export interface SignupRequest {
  email: string;
  phoneNumber: string;
  password: string;
  firstName: string;
  lastName: string;
  roleType?: string;
}

export interface AuthResponse {
  accessToken: string;
  refreshToken: string;
  tokenType: string;
  userRole: string;
  userId: number;
  email: string;
  firstName: string;
  lastName?: string;
}

export interface User {
  id: number;
  email: string;
  phone?: string;
  firstName: string;
  lastName?: string;
  profileImage?: string;
  isEmailVerified: boolean;
  isPhoneVerified: boolean;
}

// Product Types
export interface Product {
  id: number;
  name: string;
  description?: string;
  variety: string;
  origin?: string;
  price: number;
  unit: string;
  stockQuantity: number;
  minOrderQuantity: number;
  maxOrderQuantity: number;
  weightPerUnit?: number;
  isPremium: boolean;
  isOrganic: boolean;
  isFeatured: boolean;
  isAvailable: boolean;
  seasonStart?: string;
  seasonEnd?: string;
  ripenessLevel?: string;
  shelfLifeDays?: number;
  imageUrls: string[];
  tags: string[];
  caloriesPer100g?: number;
  sugarContent?: string;
  vitaminC?: string;
  inStock: boolean;
  inSeason: boolean;
}

// Cart Types
export interface CartItem {
  id: number;
  productId: number;
  productName: string;
  productVariety: string;
  productImageUrl?: string;
  quantity: number;
  unitPrice: number;
  totalPrice: number;
  unit: string;
  specialInstructions?: string;
  isAvailable: boolean;
  stockQuantity: number;
  minOrderQuantity: number;
  maxOrderQuantity: number;
}

export interface AddToCartRequest {
  productId: number;
  quantity: number;
  specialInstructions?: string;
}

export interface CartSummary {
  totalAmount: number;
  itemCount: number;
  totalQuantity: number;
}

// Order Types
export interface DeliveryAddress {
  addressLine1: string;
  addressLine2?: string;
  city: string;
  state: string;
  postalCode: string;
  country: string;
  landmark?: string;
  contactPerson: string;
  contactPhone: string;
  deliveryInstructions?: string;
  latitude?: number;
  longitude?: number;
}

export interface Order {
  id: number;
  orderNumber: string;
  status: OrderStatus;
  orderDate: string;
  expectedDeliveryDate?: string;
  actualDeliveryDate?: string;
  subtotal: number;
  taxAmount: number;
  deliveryCharge: number;
  discountAmount: number;
  totalAmount: number;
  paymentStatus: PaymentStatus;
  paymentMethod: PaymentMethod;
  deliveryAddress: DeliveryAddress;
  specialInstructions?: string;
  orderItems: OrderItem[];
  trackingNumber?: string;
}

export interface OrderItem {
  id: number;
  productName: string;
  productVariety?: string;
  quantity: number;
  unitPrice: number;
  totalPrice: number;
  unit: string;
  specialInstructions?: string;
  productImageUrl?: string;
}

export enum OrderStatus {
  PENDING = 'PENDING',
  CONFIRMED = 'CONFIRMED',
  PACKED = 'PACKED',
  SHIPPED = 'SHIPPED',
  OUT_FOR_DELIVERY = 'OUT_FOR_DELIVERY',
  DELIVERED = 'DELIVERED',
  CANCELLED = 'CANCELLED',
  RETURNED = 'RETURNED',
  REFUNDED = 'REFUNDED'
}

export enum PaymentStatus {
  PENDING = 'PENDING',
  PROCESSING = 'PROCESSING',
  COMPLETED = 'COMPLETED',
  FAILED = 'FAILED',
  CANCELLED = 'CANCELLED',
  REFUNDED = 'REFUNDED',
  PARTIAL_REFUND = 'PARTIAL_REFUND'
}

export enum PaymentMethod {
  CASH_ON_DELIVERY = 'CASH_ON_DELIVERY',
  UPI = 'UPI',
  CREDIT_CARD = 'CREDIT_CARD',
  DEBIT_CARD = 'DEBIT_CARD',
  NET_BANKING = 'NET_BANKING',
  WALLET = 'WALLET',
  EMI = 'EMI'
}

// Navigation Types
export type RootStackParamList = {
  Auth: undefined;
  Main: undefined;
  Login: undefined;
  Register: undefined;
  Home: undefined;
  ProductDetails: { productId: number };
  Cart: undefined;
  Checkout: undefined;
  OrderHistory: undefined;
  OrderDetails: { orderId: number };
  Profile: undefined;
};