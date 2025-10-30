import { useState } from 'react'
import { NavLink } from 'react-router-dom'
import { Button } from 'react-bootstrap'
import {
  Activity,
  BarChart3,
  Beef,
  Boxes,
  ClipboardCheck,
  ClipboardList,
  CreditCard,
  Home,
  Milk,
  ShieldCheck,
  Users,
} from 'lucide-react'
import styles from './Sidebar.module.css'

const menuItems = [
  { to: '/', label: 'Dashboard', icon: Home },
  { to: '/goats', label: 'Herd', icon: Beef },
  { to: '/breeding', label: 'Breeding', icon: ClipboardList },
  { to: '/feed', label: 'Feed & Nutrition', icon: Milk },
  { to: '/health', label: 'Health', icon: Activity },
  { to: '/sales', label: 'Sales', icon: CreditCard },
  { to: '/inventory', label: 'Inventory', icon: Boxes },
  { to: '/finance', label: 'Finance', icon: BarChart3 },
  { to: '/reports', label: 'Reports', icon: ClipboardCheck },
  { to: '/users', label: 'Users', icon: ShieldCheck },
]

const Sidebar = () => {
  const [collapsed, setCollapsed] = useState(false)

  return (
    <aside className={`${styles.sidebar} ${collapsed ? styles.collapsed : ''}`}>
      <div className={styles.brand}>
        <span className="fw-bold">Goat Farm Pro</span>
        <Button variant="outline-light" size="sm" onClick={() => setCollapsed((prev) => !prev)}>
          {collapsed ? '>' : '<'}
        </Button>
      </div>
      <nav className={styles.nav}>
        {menuItems.map(({ to, label, icon }) => {
          const Icon = icon
          return (
            <NavLink key={to} to={to} end className={({ isActive }) => `${styles.link} ${isActive ? styles.active : ''}`}>
              <Icon size={18} className="me-2" />
              <span className={styles.linkLabel}>{label}</span>
            </NavLink>
          )
        })}
      </nav>
    </aside>
  )
}

export default Sidebar
