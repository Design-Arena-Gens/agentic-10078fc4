import { Navigate, Route, Routes } from 'react-router-dom'
import ProtectedRoute from './components/global/ProtectedRoute.jsx'
import AppLayout from './components/global/AppLayout.jsx'
import DashboardPage from './pages/Dashboard.jsx'
import GoatsPage from './pages/Goats.jsx'
import BreedingPage from './pages/Breeding.jsx'
import FeedPage from './pages/Feed.jsx'
import HealthPage from './pages/Health.jsx'
import SalesPage from './pages/Sales.jsx'
import InventoryPage from './pages/Inventory.jsx'
import FinancePage from './pages/Finance.jsx'
import ReportsPage from './pages/Reports.jsx'
import UsersPage from './pages/Users.jsx'
import LoginPage from './pages/Login.jsx'

function App() {
  return (
    <Routes>
      <Route path="/login" element={<LoginPage />} />
      <Route
        path="/"
        element={(
          <ProtectedRoute>
            <AppLayout />
          </ProtectedRoute>
        )}
      >
        <Route index element={<DashboardPage />} />
        <Route path="goats" element={<GoatsPage />} />
        <Route path="breeding" element={<BreedingPage />} />
        <Route path="feed" element={<FeedPage />} />
        <Route path="health" element={<HealthPage />} />
        <Route path="sales" element={<SalesPage />} />
        <Route path="inventory" element={<InventoryPage />} />
        <Route path="finance" element={<FinancePage />} />
        <Route path="reports" element={<ReportsPage />} />
        <Route path="users" element={<UsersPage />} />
      </Route>
      <Route path="*" element={<Navigate to="/" />} />
    </Routes>
  )
}

export default App
