import './App.css'
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom'
import TenderList from './components/TenderList'
import TenderItemList from './components/TenderItemList'
import LoginPage from './pages/LoginPage'
import ProtectedRoute from './components/ProtectedRoute'
import { useAuth } from './context/AuthContext'

function App() {
  const { isAuthenticated, user, logout } = useAuth()

  return (
    <Router>
      <div className="app">
        <nav className="navbar">
          <div className="nav-container">
            <Link to="/" className="nav-logo">
              TenderTrack
            </Link>
            <ul className="nav-menu">
              <li className="nav-item">
                <Link to="/" className="nav-link">
                  Home
                </Link>
              </li>
              <li className="nav-item">
                <Link to="/tenders" className="nav-link">
                  Tenders
                </Link>
              </li>
              <li className="nav-item">
                <Link to="/items" className="nav-link">
                  Tender Items
                </Link>
              </li>
              {isAuthenticated ? (
                <>
                  <li className="nav-item nav-user">{user?.username} ({user?.role})</li>
                  <li className="nav-item">
                    <button type="button" onClick={logout} className="logout-button">
                      Logout
                    </button>
                  </li>
                </>
              ) : (
                <li className="nav-item">
                  <Link to="/login" className="nav-link">
                    Login
                  </Link>
                </li>
              )}
            </ul>
          </div>
        </nav>

        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/login" element={<LoginPage />} />
          <Route
            path="/tenders"
            element={
              <ProtectedRoute allowedRoles={['USER', 'ADMIN']}>
                <TenderList />
              </ProtectedRoute>
            }
          />
          <Route
            path="/items"
            element={
              <ProtectedRoute allowedRoles={['USER', 'ADMIN']}>
                <TenderItemList />
              </ProtectedRoute>
            }
          />
        </Routes>
      </div>
    </Router>
  )
}

function Home() {
  return (
    <div className="container">
      <h1>Welcome to TenderTrack</h1>
      <p>A tender management system for storing and searching tender items for rate comparison.</p>
      <div className="feature-grid">
        <div className="feature-card">
          <h3>📊 Tender Management</h3>
          <p>Manage all your tenders in one place</p>
        </div>
        <div className="feature-card">
          <h3>🔍 Advanced Search</h3>
          <p>Search and filter tender items easily</p>
        </div>
        <div className="feature-card">
          <h3>💰 Rate Comparison</h3>
          <p>Compare rates across different tenders</p>
        </div>
        <div className="feature-card">
          <h3>📈 Analytics</h3>
          <p>Get insights from tender data</p>
        </div>
      </div>
    </div>
  )
}

export default App

