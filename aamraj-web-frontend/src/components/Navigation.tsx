import React from 'react';
import { Link, useLocation } from 'react-router-dom';
import './Navigation.css';

const Navigation: React.FC = () => {
  const location = useLocation();

  const isActive = (path: string) => {
    return location.pathname === path;
  };

  return (
    <nav className="navigation">
      <div className="nav-brand">
        <Link to="/" className="brand-link">
          <span className="brand-emoji">🥭</span>
          <span className="brand-text">AAMRAJ MANGO</span>
        </Link>
      </div>
      
      <div className="nav-links">
        <Link 
          to="/" 
          className={`nav-link ${isActive('/') ? 'active' : ''}`}
        >
          🏠 Home
        </Link>
        <Link 
          to="/customer" 
          className={`nav-link ${isActive('/customer') ? 'active' : ''}`}
        >
          🛒 Customer
        </Link>
        <Link 
          to="/hub-management" 
          className={`nav-link ${isActive('/hub-management') ? 'active' : ''}`}
        >
          🏪 Hub Management
        </Link>
        <Link 
          to="/delivery-tracking" 
          className={`nav-link ${isActive('/delivery-tracking') ? 'active' : ''}`}
        >
          🚚 Delivery Tracking
        </Link>
        <Link 
          to="/super-admin" 
          className={`nav-link ${isActive('/super-admin') ? 'active' : ''}`}
        >
          👑 Super Admin
        </Link>
      </div>
    </nav>
  );
};

export default Navigation;