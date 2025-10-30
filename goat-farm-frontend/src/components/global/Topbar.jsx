import { Navbar, Button, Dropdown } from 'react-bootstrap'
import { useAuth } from '../../context/AuthContext.jsx'

const Topbar = () => {
  const { user, logout } = useAuth()

  return (
    <Navbar bg="white" className="shadow-sm px-3" expand="lg">
      <Navbar.Brand className="fw-semibold">Commercial Goat Farm Management</Navbar.Brand>
      <Navbar.Toggle aria-controls="topbar-nav" />
      <Navbar.Collapse id="topbar-nav" className="justify-content-end">
        <Dropdown align="end">
          <Dropdown.Toggle variant="outline-primary" id="user-menu">
            {user?.username || 'User'}
          </Dropdown.Toggle>
          <Dropdown.Menu>
            <Dropdown.Item disabled>
              Roles: {user?.roles?.join(', ') || 'N/A'}
            </Dropdown.Item>
            <Dropdown.Divider />
            <Dropdown.Item as={Button} variant="link" onClick={logout} className="text-danger">
              Sign out
            </Dropdown.Item>
          </Dropdown.Menu>
        </Dropdown>
      </Navbar.Collapse>
    </Navbar>
  )
}

export default Topbar
