import React, { useState } from 'react';
import './SuperAdmin.css';

interface SystemMetrics {
  totalUsers: number;
  totalOrders: number;
  totalHubs: number;
  totalRevenue: number;
  activeDeliveries: number;
  systemUptime: string;
}

interface UserStats {
  customers: number;
  hubAdmins: number;
  deliveryPartners: number;
  superAdmins: number;
}

const SuperAdmin: React.FC = () => {
  const [activeTab, setActiveTab] = useState<'overview' | 'users' | 'analytics' | 'settings'>('overview');

  const systemMetrics: SystemMetrics = {
    totalUsers: 1250,
    totalOrders: 8943,
    totalHubs: 15,
    totalRevenue: 2845600,
    activeDeliveries: 67,
    systemUptime: "99.8%"
  };

  const userStats: UserStats = {
    customers: 1180,
    hubAdmins: 45,
    deliveryPartners: 23,
    superAdmins: 2
  };

  const recentActivities = [
    "New hub registered in Chennai",
    "System backup completed successfully",
    "Monthly revenue report generated",
    "Security audit completed",
    "Database optimization performed"
  ];

  const systemAlerts = [
    { type: "warning", message: "Hub 3 inventory low" },
    { type: "info", message: "Scheduled maintenance tonight" },
    { type: "success", message: "All systems operational" }
  ];

  const formatCurrency = (amount: number) => {
    return new Intl.NumberFormat('en-IN', {
      style: 'currency',
      currency: 'INR',
      minimumFractionDigits: 0
    }).format(amount);
  };

  const getAlertColor = (type: string) => {
    switch (type) {
      case 'warning':
        return '#FF9800';
      case 'info':
        return '#2196F3';
      case 'success':
        return '#4CAF50';
      case 'error':
        return '#f44336';
      default:
        return '#666';
    }
  };

  return (
    <div className="super-admin">
      <div className="dashboard-header">
        <h1>👑 Super Admin Dashboard</h1>
        <div className="admin-info">
          System Administrator
        </div>
      </div>

      <div className="tab-navigation">
        <button 
          className={`tab-btn ${activeTab === 'overview' ? 'active' : ''}`}
          onClick={() => setActiveTab('overview')}
        >
          📊 Overview
        </button>
        <button 
          className={`tab-btn ${activeTab === 'users' ? 'active' : ''}`}
          onClick={() => setActiveTab('users')}
        >
          👥 Users
        </button>
        <button 
          className={`tab-btn ${activeTab === 'analytics' ? 'active' : ''}`}
          onClick={() => setActiveTab('analytics')}
        >
          📈 Analytics
        </button>
        <button 
          className={`tab-btn ${activeTab === 'settings' ? 'active' : ''}`}
          onClick={() => setActiveTab('settings')}
        >
          ⚙️ Settings
        </button>
      </div>

      {activeTab === 'overview' && (
        <div className="overview-section">
          <div className="metrics-grid">
            <div className="metric-card">
              <div className="metric-icon">👥</div>
              <div className="metric-value">{systemMetrics.totalUsers.toLocaleString()}</div>
              <div className="metric-label">Total Users</div>
            </div>
            <div className="metric-card">
              <div className="metric-icon">📦</div>
              <div className="metric-value">{systemMetrics.totalOrders.toLocaleString()}</div>
              <div className="metric-label">Total Orders</div>
            </div>
            <div className="metric-card">
              <div className="metric-icon">🏪</div>
              <div className="metric-value">{systemMetrics.totalHubs}</div>
              <div className="metric-label">Active Hubs</div>
            </div>
            <div className="metric-card">
              <div className="metric-icon">💰</div>
              <div className="metric-value">{formatCurrency(systemMetrics.totalRevenue)}</div>
              <div className="metric-label">Total Revenue</div>
            </div>
            <div className="metric-card">
              <div className="metric-icon">🚚</div>
              <div className="metric-value">{systemMetrics.activeDeliveries}</div>
              <div className="metric-label">Active Deliveries</div>
            </div>
            <div className="metric-card">
              <div className="metric-icon">⚡</div>
              <div className="metric-value">{systemMetrics.systemUptime}</div>
              <div className="metric-label">System Uptime</div>
            </div>
          </div>

          <div className="alerts-section">
            <h2>System Alerts</h2>
            <div className="alerts-grid">
              {systemAlerts.map((alert, index) => (
                <div key={index} className="alert-card">
                  <div 
                    className="alert-indicator"
                    style={{ backgroundColor: getAlertColor(alert.type) }}
                  ></div>
                  <div className="alert-message">{alert.message}</div>
                </div>
              ))}
            </div>
          </div>

          <div className="activities-section">
            <h2>Recent Activities</h2>
            <div className="activities-list">
              {recentActivities.map((activity, index) => (
                <div key={index} className="activity-item">
                  <div className="activity-dot"></div>
                  <div className="activity-text">{activity}</div>
                </div>
              ))}
            </div>
          </div>
        </div>
      )}

      {activeTab === 'users' && (
        <div className="users-section">
          <h2>User Management</h2>
          <div className="user-stats-grid">
            <div className="user-stat-card">
              <div className="stat-icon">🛍️</div>
              <div className="stat-value">{userStats.customers}</div>
              <div className="stat-label">Customers</div>
              <button className="manage-btn">Manage</button>
            </div>
            <div className="user-stat-card">
              <div className="stat-icon">🏪</div>
              <div className="stat-value">{userStats.hubAdmins}</div>
              <div className="stat-label">Hub Admins</div>
              <button className="manage-btn">Manage</button>
            </div>
            <div className="user-stat-card">
              <div className="stat-icon">🚚</div>
              <div className="stat-value">{userStats.deliveryPartners}</div>
              <div className="stat-label">Delivery Partners</div>
              <button className="manage-btn">Manage</button>
            </div>
            <div className="user-stat-card">
              <div className="stat-icon">👑</div>
              <div className="stat-value">{userStats.superAdmins}</div>
              <div className="stat-label">Super Admins</div>
              <button className="manage-btn">Manage</button>
            </div>
          </div>

          <div className="user-actions">
            <button className="action-btn primary">Add New User</button>
            <button className="action-btn">Export User Data</button>
            <button className="action-btn">User Activity Report</button>
          </div>
        </div>
      )}

      {activeTab === 'analytics' && (
        <div className="analytics-section">
          <h2>System Analytics</h2>
          <div className="analytics-grid">
            <div className="analytics-card">
              <h3>📊 Performance Metrics</h3>
              <p>View detailed system performance data</p>
              <button className="view-btn">View Report</button>
            </div>
            <div className="analytics-card">
              <h3>💹 Revenue Analytics</h3>
              <p>Analyze revenue trends and forecasts</p>
              <button className="view-btn">View Report</button>
            </div>
            <div className="analytics-card">
              <h3>📈 User Growth</h3>
              <p>Track user acquisition and retention</p>
              <button className="view-btn">View Report</button>
            </div>
            <div className="analytics-card">
              <h3>🚀 Delivery Analytics</h3>
              <p>Monitor delivery performance metrics</p>
              <button className="view-btn">View Report</button>
            </div>
          </div>
        </div>
      )}

      {activeTab === 'settings' && (
        <div className="settings-section">
          <h2>System Settings</h2>
          <div className="settings-grid">
            <div className="settings-card">
              <h3>🔧 System Configuration</h3>
              <p>Configure system-wide settings</p>
              <button className="config-btn">Configure</button>
            </div>
            <div className="settings-card">
              <h3>🔒 Security Settings</h3>
              <p>Manage security and access controls</p>
              <button className="config-btn">Configure</button>
            </div>
            <div className="settings-card">
              <h3>📧 Notification Settings</h3>
              <p>Configure system notifications</p>
              <button className="config-btn">Configure</button>
            </div>
            <div className="settings-card">
              <h3>💾 Backup & Recovery</h3>
              <p>Manage data backup and recovery</p>
              <button className="config-btn">Configure</button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default SuperAdmin;