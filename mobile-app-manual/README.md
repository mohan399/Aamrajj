# Aamraj Mango Delivery Platform - Mobile App

## Overview
This is the customer-facing React Native mobile application for the Aamraj Mango Delivery Platform. The app allows customers to browse, search, and order fresh mangoes directly from farms.

## Features

### Sprint 2 Implementation (Current)
- ✅ **Authentication System**
  - User registration and login
  - JWT token-based authentication
  - Secure token storage with AsyncStorage
  - Automatic token refresh

- ✅ **Navigation Structure**
  - Stack navigation for auth flow
  - Bottom tab navigation for main app
  - Type-safe navigation with TypeScript

- ✅ **State Management**
  - Redux Toolkit for global state
  - Redux Persist for data persistence
  - Separate slices for auth, products, and cart

- ✅ **UI Components**
  - Mango-themed color scheme
  - Custom loading screens
  - Responsive layouts

- ⚠️ **Home Screen**
  - Welcome section with user greeting
  - Featured products display
  - Premium and organic product sections
  - Quick action buttons

- 🔄 **Planned Features**
  - Product catalog with search and filters
  - Shopping cart functionality
  - Order placement and tracking
  - User profile management

## Technical Stack

- **Framework**: React Native 0.72.6
- **Language**: TypeScript
- **State Management**: Redux Toolkit with Redux Persist
- **Navigation**: React Navigation v6
- **HTTP Client**: Axios
- **UI Library**: React Native Paper
- **Icons**: React Native Vector Icons

## Project Structure

```
src/
├── components/         # Reusable UI components
│   └── common/        # Common components (LoadingScreen, etc.)
├── navigation/        # Navigation configuration
├── screens/          # Screen components
│   ├── auth/         # Authentication screens
│   └── main/         # Main app screens
├── services/         # API services and utilities
├── store/           # Redux store and slices
│   └── slices/      # Redux slices (auth, cart, products)
├── theme/           # Theme configuration and colors
├── types/           # TypeScript type definitions
└── utils/           # Utility functions
```

## Prerequisites

- Node.js (≥16.x)
- React Native CLI
- Android Studio (for Android development)
- Xcode (for iOS development, macOS only)

## Installation

1. **Install Dependencies**
   ```bash
   npm install
   ```

2. **iOS Setup** (macOS only)
   ```bash
   cd ios && pod install && cd ..
   ```

3. **Start Metro Bundler**
   ```bash
   npm start
   ```

4. **Run on Android**
   ```bash
   npm run android
   ```

5. **Run on iOS** (macOS only)
   ```bash
   npm run ios
   ```

## Configuration

### Environment Setup
Update the API base URL in `src/services/ApiService.ts`:
```typescript
const API_BASE_URL = 'http://your-backend-url:8080/api';
```

### Backend Integration
The app is designed to integrate with the Spring Boot backend running on `localhost:8080`. Make sure the backend is running before testing the mobile app.

## Available Scripts

- `npm start` - Start Metro bundler
- `npm run android` - Run on Android device/emulator
- `npm run ios` - Run on iOS device/simulator
- `npm run lint` - Run ESLint
- `npm run type-check` - Run TypeScript type checking
- `npm test` - Run tests

## API Integration

The app integrates with the following backend endpoints:

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/signup` - User registration
- `POST /api/auth/refresh-token` - Token refresh

### Products
- `GET /api/customer/products` - Get all products
- `GET /api/customer/products/featured` - Get featured products
- `GET /api/customer/products/premium` - Get premium products
- `GET /api/customer/products/organic` - Get organic products
- `GET /api/customer/products/search` - Search products

### Cart
- `POST /api/customer/cart/add` - Add item to cart
- `GET /api/customer/cart` - Get cart items
- `PUT /api/customer/cart/update/{id}` - Update cart item
- `DELETE /api/customer/cart/remove/{id}` - Remove cart item

## Current Status

### Completed
- ✅ Project structure and configuration
- ✅ TypeScript types for all data models
- ✅ Redux store with authentication, products, and cart slices
- ✅ API service with JWT authentication
- ✅ Navigation setup with type safety
- ✅ Authentication screens (Login/Register)
- ✅ Basic main screens structure
- ✅ Mango-themed design system

### In Progress
- 🔄 Home screen product display
- 🔄 API integration testing

### Next Steps (Sprint 3)
- 📋 Complete product catalog screen
- 📋 Implement search functionality
- 📋 Shopping cart management
- 📋 Order placement flow
- 📋 User profile screen

## Design System

### Colors
- **Primary**: #FF8C00 (Mango Orange)
- **Secondary**: #32CD32 (Lime Green)
- **Background**: #FFFEF7 (Off White)
- **Surface**: #FFFFFF (White)
- **Accent**: #FFA500 (Orange)

### Typography
- System fonts with proper font weights
- Consistent sizing scale
- Proper color contrast

## Known Issues

1. **Dependencies**: Some packages show deprecation warnings - will be updated in future versions
2. **Type Safety**: Some Redux actions may need stricter typing
3. **Image Handling**: Product images need placeholder handling

## Contributing

1. Follow the established folder structure
2. Use TypeScript for all new components
3. Follow the existing naming conventions
4. Test on both iOS and Android before submitting

## Testing

Currently, the app uses the basic React Native testing setup. More comprehensive testing will be added in future sprints.

## License

This project is part of the Aamraj Mango Delivery Platform and is proprietary software.

---

For backend documentation, see the main project README.md in the root directory.