import React, { useState, useEffect } from 'react';
import './Home.css';

interface ApiStatus {
  status: string;
  message: string;
}

const Home: React.FC = () => {
  const [apiStatus, setApiStatus] = useState<ApiStatus | null>(null);
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    // Test connection to backend
    fetch('http://localhost:8080/api/health')
      .then(response => {
        if (response.ok) {
          setApiStatus({ status: 'connected', message: 'Backend connected successfully!' });
        } else {
          setApiStatus({ status: 'error', message: 'Backend connection failed' });
        }
      })
      .catch(error => {
        setApiStatus({ status: 'error', message: 'Backend not reachable' });
      })
      .finally(() => {
        setIsLoading(false);
      });
  }, []);

  return (
    <div className="home">
      <div className="hero-section">
        <div className="mango-logo">
          <h1>🥭</h1>
        </div>
        <h1>AAMRAJ MANGO DELIVERY PLATFORM</h1>
        <p className="platform-subtitle">Fresh Mangoes Delivered to Your Doorstep</p>
        
        <div className="status-section">
          {isLoading ? (
            <p>Checking backend connection...</p>
          ) : (
            <div className={`status-indicator ${apiStatus?.status}`}>
              <strong>Backend Status:</strong> {apiStatus?.message}
            </div>
          )}
        </div>
      </div>

      <div className="platform-info">
        <h2>Platform Features</h2>
        <div className="features-grid">
          <div className="feature-card">
            <h3>🛒 Customer Orders</h3>
            <p>Browse premium mangoes, manage cart, and track orders in real-time</p>
            <div className="feature-stats">
              <span>✓ Premium Quality</span>
              <span>✓ Real-time Tracking</span>
              <span>✓ Easy Ordering</span>
            </div>
          </div>
          <div className="feature-card">
            <h3>🏪 Hub Management</h3>
            <p>Comprehensive inventory management and inter-hub logistics</p>
            <div className="feature-stats">
              <span>✓ Inventory Control</span>
              <span>✓ Stock Monitoring</span>
              <span>✓ Hub Transfers</span>
            </div>
          </div>
          <div className="feature-card">
            <h3>🚚 Delivery Tracking</h3>
            <p>Monitor deliveries, manage partners, and ensure timely delivery</p>
            <div className="feature-stats">
              <span>✓ Live Tracking</span>
              <span>✓ Partner Management</span>
              <span>✓ Route Optimization</span>
            </div>
          </div>
          <div className="feature-card">
            <h3>👑 Super Admin</h3>
            <p>Complete platform oversight with analytics and user management</p>
            <div className="feature-stats">
              <span>✓ System Analytics</span>
              <span>✓ User Management</span>
              <span>✓ Revenue Tracking</span>
            </div>
          </div>
        </div>
      </div>

      <div className="quick-stats">
        <h2>Platform Statistics</h2>
        <div className="stats-grid">
          <div className="stat-item">
            <div className="stat-number">1,250+</div>
            <div className="stat-label">Happy Customers</div>
          </div>
          <div className="stat-item">
            <div className="stat-number">15</div>
            <div className="stat-label">Active Hubs</div>
          </div>
          <div className="stat-item">
            <div className="stat-number">8,943</div>
            <div className="stat-label">Orders Delivered</div>
          </div>
          <div className="stat-item">
            <div className="stat-number">99.8%</div>
            <div className="stat-label">System Uptime</div>
          </div>
        </div>
      </div>

      <div className="tech-stack">
        <h3>Tech Stack</h3>
        <p>
          <strong>Backend:</strong> Spring Boot 3.5.7 + PostgreSQL + JWT Authentication<br/>
          <strong>Frontend:</strong> React + TypeScript + React Router<br/>
          <strong>Database:</strong> PostgreSQL 17 with Hibernate ORM<br/>
          <strong>Security:</strong> JWT-based authentication with role-based access control
        </p>
      </div>
    </div>
  );
};

export default Home;