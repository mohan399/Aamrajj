import React from 'react';
import { View, Text, StyleSheet } from 'react-native';

const ProductsScreen: React.FC = () => {
  return (
    <View style={styles.container}>
      <Text style={styles.title}>Products Screen</Text>
      <Text style={styles.subtitle}>Coming Soon!</Text>
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    backgroundColor: '#FFFEF7',
  },
  title: {
    fontSize: 24,
    fontWeight: 'bold',
    color: '#FF8C00',
    marginBottom: 8,
  },
  subtitle: {
    fontSize: 16,
    color: '#666',
  },
});

export default ProductsScreen;