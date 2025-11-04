import React, { useState } from 'react';
import './HubManagement.css';

interface InventoryItem {
  id: number;
  productName: string;
  variety: string;
  currentStock: number;
  minStock: number;
  maxStock: number;
  status: 'In Stock' | 'Low Stock' | 'Out of Stock';
}

interface Hub {
  id: number;
  name: string;
  location: string;
  capacity: number;
  currentUtilization: number;
  status: 'Active' | 'Maintenance' | 'Inactive';
}

const HubManagement: React.FC = () => {
  const [activeTab, setActiveTab] = useState<'inventory' | 'hubs' | 'transfers'>('inventory');

  const sampleInventory: InventoryItem[] = [
    {
      id: 1,
      productName: "Alphonso Mango",
      variety: "Premium",
      currentStock: 150,
      minStock: 50,
      maxStock: 300,
      status: 'In Stock'
    },
    {
      id: 2,
      productName: "Kesar Mango",
      variety: "Sweet",
      currentStock: 25,
      minStock: 30,
      maxStock: 200,
      status: 'Low Stock'
    },
    {
      id: 3,
      productName: "Dasheri Mango",
      variety: "Classic",
      currentStock: 0,
      minStock: 20,
      maxStock: 150,
      status: 'Out of Stock'
    }
  ];

  const sampleHubs: Hub[] = [
    {
      id: 1,
      name: "Mumbai Central Hub",
      location: "Mumbai, Maharashtra",
      capacity: 1000,
      currentUtilization: 750,
      status: 'Active'
    },
    {
      id: 2,
      name: "Delhi North Hub",
      location: "Delhi, NCR",
      capacity: 800,
      currentUtilization: 600,
      status: 'Active'
    },
    {
      id: 3,
      name: "Bangalore Tech Hub",
      location: "Bangalore, Karnataka",
      capacity: 600,
      currentUtilization: 100,
      status: 'Maintenance'
    }
  ];

  const getStatusColor = (status: string) => {
    switch (status) {
      case 'In Stock':
      case 'Active':
        return '#4CAF50';
      case 'Low Stock':
      case 'Maintenance':
        return '#FF9800';
      case 'Out of Stock':
      case 'Inactive':
        return '#f44336';
      default:
        return '#666';
    }
  };

  return (
    <div className="hub-management">
      <div className="dashboard-header">
        <h1>🏪 Hub Management Dashboard</h1>
        <div className="admin-info">
          Hub Admin Panel
        </div>
      </div>

      <div className="tab-navigation">
        <button 
          className={`tab-btn ${activeTab === 'inventory' ? 'active' : ''}`}
          onClick={() => setActiveTab('inventory')}
        >
          📦 Inventory
        </button>
        <button 
          className={`tab-btn ${activeTab === 'hubs' ? 'active' : ''}`}
          onClick={() => setActiveTab('hubs')}
        >
          🏪 Hubs
        </button>
        <button 
          className={`tab-btn ${activeTab === 'transfers' ? 'active' : ''}`}
          onClick={() => setActiveTab('transfers')}
        >
          🚛 Transfers
        </button>
      </div>

      {activeTab === 'inventory' && (
        <div className="inventory-section">
          <h2>Inventory Management</h2>
          <div className="inventory-grid">
            {sampleInventory.map(item => (
              <div key={item.id} className="inventory-card">
                <h3>{item.productName}</h3>
                <p className="variety">{item.variety}</p>
                <div className="stock-info">
                  <div className="current-stock">
                    <strong>Current: {item.currentStock}kg</strong>
                  </div>
                  <div className="stock-range">
                    Min: {item.minStock}kg | Max: {item.maxStock}kg
                  </div>
                  <div 
                    className="status-badge"
                    style={{ backgroundColor: getStatusColor(item.status) }}
                  >
                    {item.status}
                  </div>
                </div>
                <button className="action-btn">Update Stock</button>
              </div>
            ))}
          </div>
        </div>
      )}

      {activeTab === 'hubs' && (
        <div className="hubs-section">
          <h2>Hub Operations</h2>
          <div className="hubs-grid">
            {sampleHubs.map(hub => (
              <div key={hub.id} className="hub-card">
                <h3>{hub.name}</h3>
                <p className="location">📍 {hub.location}</p>
                <div className="capacity-info">
                  <div className="utilization-bar">
                    <div 
                      className="utilization-fill"
                      style={{ 
                        width: `${(hub.currentUtilization / hub.capacity) * 100}%`,
                        backgroundColor: hub.currentUtilization > hub.capacity * 0.8 ? '#FF9800' : '#4CAF50'
                      }}
                    ></div>
                  </div>
                  <div className="capacity-text">
                    {hub.currentUtilization}kg / {hub.capacity}kg
                  </div>
                  <div 
                    className="status-badge"
                    style={{ backgroundColor: getStatusColor(hub.status) }}
                  >
                    {hub.status}
                  </div>
                </div>
                <button className="action-btn">Manage Hub</button>
              </div>
            ))}
          </div>
        </div>
      )}

      {activeTab === 'transfers' && (
        <div className="transfers-section">
          <h2>Hub Transfers</h2>
          <div className="transfer-controls">
            <button className="action-btn primary">New Transfer</button>
            <button className="action-btn">Transfer History</button>
          </div>
          <div className="transfer-info">
            <div className="info-card">
              <h3>🚛 Active Transfers</h3>
              <p>3 transfers in progress</p>
            </div>
            <div className="info-card">
              <h3>📋 Pending Approvals</h3>
              <p>2 transfers awaiting approval</p>
            </div>
            <div className="info-card">
              <h3>✅ Completed Today</h3>
              <p>8 transfers completed</p>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default HubManagement;