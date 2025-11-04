import { MD3LightTheme, configureFonts } from 'react-native-paper';

const fontConfig = {
  web: {
    regular: {
      fontFamily: 'sans-serif',
      fontWeight: 'normal',
    },
    medium: {
      fontFamily: 'sans-serif-medium',
      fontWeight: 'normal',
    },
    light: {
      fontFamily: 'sans-serif-light',
      fontWeight: 'normal',
    },
    thin: {
      fontFamily: 'sans-serif-thin',
      fontWeight: 'normal',
    },
  },
  ios: {
    regular: {
      fontFamily: 'System',
      fontWeight: '400',
    },
    medium: {
      fontFamily: 'System',
      fontWeight: '500',
    },
    light: {
      fontFamily: 'System',
      fontWeight: '300',
    },
    thin: {
      fontFamily: 'System',
      fontWeight: '100',
    },
  },
  android: {
    regular: {
      fontFamily: 'sans-serif',
      fontWeight: 'normal',
    },
    medium: {
      fontFamily: 'sans-serif-medium',
      fontWeight: 'normal',
    },
    light: {
      fontFamily: 'sans-serif-light',
      fontWeight: 'normal',
    },
    thin: {
      fontFamily: 'sans-serif-thin',
      fontWeight: 'normal',
    },
  },
};

export const theme = {
  ...MD3LightTheme,
  fonts: configureFonts({ config: fontConfig }),
  colors: {
    ...MD3LightTheme.colors,
    primary: '#FF8C00', // Mango Orange
    primaryContainer: '#FFE4B5', // Light Mango
    secondary: '#32CD32', // Lime Green
    secondaryContainer: '#F0FFF0', // Honeydew
    tertiary: '#FFA500', // Orange
    tertiaryContainer: '#FFEFD5', // Papaya Whip
    surface: '#FFFFFF',
    surfaceVariant: '#FFF8DC', // Cornsilk
    background: '#FFFEF7', // Off White
    error: '#B00020',
    errorContainer: '#FFEAEA',
    onPrimary: '#FFFFFF',
    onPrimaryContainer: '#2E1A00',
    onSecondary: '#FFFFFF',
    onSecondaryContainer: '#0A2F0A',
    onTertiary: '#FFFFFF',
    onTertiaryContainer: '#2E1A00',
    onSurface: '#1C1B1F',
    onSurfaceVariant: '#49454F',
    onBackground: '#1C1B1F',
    onError: '#FFFFFF',
    onErrorContainer: '#410E0B',
    outline: '#79747E',
    outlineVariant: '#CAC4D0',
    inverseSurface: '#313033',
    inverseOnSurface: '#F4EFF4',
    inversePrimary: '#FFB951',
    shadow: '#000000',
    scrim: '#000000',
    surfaceDisabled: '#E7E0EC',
    onSurfaceDisabled: '#1C1B1F',
    backdrop: '#50454F',
  },
};

export const Colors = {
  // Mango-themed color palette
  primary: '#FF8C00', // Mango Orange
  primaryLight: '#FFE4B5', // Light Mango
  primaryDark: '#FF7F00', // Dark Mango
  secondary: '#32CD32', // Lime Green
  secondaryLight: '#F0FFF0', // Honeydew
  accent: '#FFA500', // Orange
  background: '#FFFEF7', // Off White
  surface: '#FFFFFF',
  surfaceVariant: '#FFF8DC', // Cornsilk
  text: '#1C1B1F',
  textSecondary: '#49454F',
  border: '#E0E0E0',
  error: '#B00020',
  success: '#4CAF50',
  warning: '#FF9800',
  info: '#2196F3',
  // Additional mango-themed colors
  mangoYellow: '#FFDB58', // Mango Yellow
  mangoRed: '#FF6B35', // Mango Red
  leafGreen: '#228B22', // Forest Green
  lightGreen: '#90EE90', // Light Green
  cream: '#F5F5DC', // Beige
};