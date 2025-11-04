import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navigation from './components/Navigation';
import Home from './components/Home';
import CustomerDashboard from './components/CustomerDashboard';
import HubManagement from './components/HubManagement';
import DeliveryTracking from './components/DeliveryTracking';
import SuperAdmin from './components/SuperAdmin';
import './App.css';

function App() {
  return (
    <Router>
      <div className="App">
        <Navigation />
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/customer" element={<CustomerDashboard />} />
          <Route path="/hub-management" element={<HubManagement />} />
          <Route path="/delivery-tracking" element={<DeliveryTracking />} />
          <Route path="/super-admin" element={<SuperAdmin />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
