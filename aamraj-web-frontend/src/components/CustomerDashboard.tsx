import React, { useState } from 'react';
import './CustomerDashboard.css';

interface Product {
  id: number;
  name: string;
  price: number;
  variety: string;
  description: string;
  image: string;
  inStock: boolean;
}

const CustomerDashboard: React.FC = () => {
  const [cart, setCart] = useState<Product[]>([]);
  
  const sampleProducts: Product[] = [
    {
      id: 1,
      name: "Alphonso Mango",
      price: 299,
      variety: "Premium",
      description: "King of mangoes with rich, creamy texture",
      image: "🥭",
      inStock: true
    },
    {
      id: 2,
      name: "Kesar Mango",
      price: 249,
      variety: "Sweet",
      description: "Golden yellow with exceptional sweetness",
      image: "🥭",
      inStock: true
    },
    {
      id: 3,
      name: "Dasheri Mango",
      price: 199,
      variety: "Classic",
      description: "Traditional favorite with perfect aroma",
      image: "🥭",
      inStock: false
    }
  ];

  const addToCart = (product: Product) => {
    setCart([...cart, product]);
    alert(`${product.name} added to cart!`);
  };

  return (
    <div className="customer-dashboard">
      <div className="dashboard-header">
        <h1>🛒 Customer Dashboard</h1>
        <div className="cart-info">
          Cart: {cart.length} items
        </div>
      </div>

      <div className="products-section">
        <h2>Fresh Mangoes Available</h2>
        <div className="products-grid">
          {sampleProducts.map(product => (
            <div key={product.id} className={`product-card ${!product.inStock ? 'out-of-stock' : ''}`}>
              <div className="product-image">{product.image}</div>
              <h3>{product.name}</h3>
              <p className="variety">{product.variety}</p>
              <p className="description">{product.description}</p>
              <div className="price">₹{product.price}/kg</div>
              <button 
                className="add-to-cart-btn" 
                onClick={() => addToCart(product)}
                disabled={!product.inStock}
              >
                {product.inStock ? 'Add to Cart' : 'Out of Stock'}
              </button>
            </div>
          ))}
        </div>
      </div>

      <div className="features-section">
        <h2>Customer Features</h2>
        <div className="features-grid">
          <div className="feature-item">
            <h3>🛍️ Browse Products</h3>
            <p>Explore our premium mango collection</p>
          </div>
          <div className="feature-item">
            <h3>🛒 Manage Cart</h3>
            <p>Add, remove, and update quantities</p>
          </div>
          <div className="feature-item">
            <h3>📦 Track Orders</h3>
            <p>Real-time order status updates</p>
          </div>
          <div className="feature-item">
            <h3>👤 Profile Management</h3>
            <p>Update personal information and preferences</p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default CustomerDashboard;