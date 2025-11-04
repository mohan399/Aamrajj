import React, { useState } from 'react';
import './DeliveryTracking.css';

interface DeliveryOrder {
  id: number;
  orderNumber: string;
  customerName: string;
  customerAddress: string;
  items: string[];
  status: 'Pending' | 'Picked Up' | 'In Transit' | 'Out for Delivery' | 'Delivered' | 'Delayed';
  estimatedDelivery: string;
  actualDelivery?: string;
  deliveryPartner: string;
  priority: 'Low' | 'Medium' | 'High';
}

const DeliveryTracking: React.FC = () => {
  const [selectedStatus, setSelectedStatus] = useState<string>('All');

  const sampleOrders: DeliveryOrder[] = [
    {
      id: 1,
      orderNumber: "AMG001",
      customerName: "Rajesh Kumar",
      customerAddress: "123 MG Road, Mumbai",
      items: ["Alphonso Mango - 2kg", "Kesar Mango - 1kg"],
      status: "Out for Delivery",
      estimatedDelivery: "2025-11-04 18:00",
      deliveryPartner: "Amit Sharma",
      priority: "High"
    },
    {
      id: 2,
      orderNumber: "AMG002",
      customerName: "Priya Patel",
      customerAddress: "456 Park Street, Delhi",
      items: ["Dasheri Mango - 3kg"],
      status: "In Transit",
      estimatedDelivery: "2025-11-04 20:00",
      deliveryPartner: "Rohit Singh",
      priority: "Medium"
    },
    {
      id: 3,
      orderNumber: "AMG003",
      customerName: "Suresh Reddy",
      customerAddress: "789 Tech Park, Bangalore",
      items: ["Alphonso Mango - 1kg", "Kesar Mango - 2kg"],
      status: "Delivered",
      estimatedDelivery: "2025-11-04 16:00",
      actualDelivery: "2025-11-04 15:45",
      deliveryPartner: "Vikash Yadav",
      priority: "Medium"
    },
    {
      id: 4,
      orderNumber: "AMG004",
      customerName: "Anita Sharma",
      customerAddress: "321 Civil Lines, Pune",
      items: ["Premium Mix - 5kg"],
      status: "Delayed",
      estimatedDelivery: "2025-11-04 17:00",
      deliveryPartner: "Manoj Kumar",
      priority: "High"
    }
  ];

  const statusCounts = {
    'All': sampleOrders.length,
    'Pending': sampleOrders.filter(o => o.status === 'Pending').length,
    'In Transit': sampleOrders.filter(o => o.status === 'In Transit').length,
    'Out for Delivery': sampleOrders.filter(o => o.status === 'Out for Delivery').length,
    'Delivered': sampleOrders.filter(o => o.status === 'Delivered').length,
    'Delayed': sampleOrders.filter(o => o.status === 'Delayed').length,
  };

  const filteredOrders = selectedStatus === 'All' 
    ? sampleOrders 
    : sampleOrders.filter(order => order.status === selectedStatus);

  const getStatusColor = (status: string) => {
    switch (status) {
      case 'Delivered':
        return '#4CAF50';
      case 'Out for Delivery':
        return '#2196F3';
      case 'In Transit':
        return '#FF9800';
      case 'Pending':
        return '#9C27B0';
      case 'Delayed':
        return '#f44336';
      default:
        return '#666';
    }
  };

  const getPriorityColor = (priority: string) => {
    switch (priority) {
      case 'High':
        return '#f44336';
      case 'Medium':
        return '#FF9800';
      case 'Low':
        return '#4CAF50';
      default:
        return '#666';
    }
  };

  return (
    <div className="delivery-tracking">
      <div className="dashboard-header">
        <h1>🚚 Delivery Tracking Dashboard</h1>
        <div className="tracking-info">
          Real-time Tracking
        </div>
      </div>

      <div className="status-overview">
        <h2>Delivery Status Overview</h2>
        <div className="status-cards">
          {Object.entries(statusCounts).map(([status, count]) => (
            <div 
              key={status}
              className={`status-card ${selectedStatus === status ? 'active' : ''}`}
              onClick={() => setSelectedStatus(status)}
            >
              <div className="status-count">{count}</div>
              <div className="status-label">{status}</div>
            </div>
          ))}
        </div>
      </div>

      <div className="orders-section">
        <h2>Delivery Orders ({filteredOrders.length})</h2>
        <div className="orders-grid">
          {filteredOrders.map(order => (
            <div key={order.id} className="order-card">
              <div className="order-header">
                <h3>#{order.orderNumber}</h3>
                <div className="priority-badge" style={{ backgroundColor: getPriorityColor(order.priority) }}>
                  {order.priority}
                </div>
              </div>
              
              <div className="customer-info">
                <p><strong>Customer:</strong> {order.customerName}</p>
                <p><strong>Address:</strong> {order.customerAddress}</p>
              </div>

              <div className="items-info">
                <strong>Items:</strong>
                <ul>
                  {order.items.map((item, index) => (
                    <li key={index}>{item}</li>
                  ))}
                </ul>
              </div>

              <div className="delivery-info">
                <p><strong>Partner:</strong> {order.deliveryPartner}</p>
                <p><strong>Estimated:</strong> {order.estimatedDelivery}</p>
                {order.actualDelivery && (
                  <p><strong>Delivered:</strong> {order.actualDelivery}</p>
                )}
              </div>

              <div className="order-footer">
                <div 
                  className="status-badge"
                  style={{ backgroundColor: getStatusColor(order.status) }}
                >
                  {order.status}
                </div>
                <button className="track-btn">Track Live</button>
              </div>
            </div>
          ))}
        </div>
      </div>

      <div className="quick-actions">
        <h2>Quick Actions</h2>
        <div className="action-buttons">
          <button className="action-btn">📋 All Orders</button>
          <button className="action-btn">🚨 Delayed Orders</button>
          <button className="action-btn">📊 Delivery Reports</button>
          <button className="action-btn">👥 Manage Partners</button>
        </div>
      </div>
    </div>
  );
};

export default DeliveryTracking;