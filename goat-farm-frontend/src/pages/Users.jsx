import { useEffect, useMemo, useState } from 'react'
import { Alert, Badge, Button, Card, Form } from 'react-bootstrap'
import { Formik, Form as FormikForm } from 'formik'
import * as Yup from 'yup'
import { ShieldPlus } from 'lucide-react'
import userService from '../services/userService.js'
import authService from '../services/authService.js'
import EntityTable from '../components/tables/EntityTable.jsx'
import FormModal from '../components/modals/FormModal.jsx'
import FormTextInput from '../components/forms/FormTextInput.jsx'
import { useAuth } from '../context/AuthContext.jsx'

const roleOptions = ['ADMIN', 'FARM_MANAGER', 'VETERINARIAN', 'ACCOUNTANT', 'WORKER', 'VIEWER']

const registerSchema = Yup.object({
  username: Yup.string().min(4).required('Username is required'),
  password: Yup.string().min(8, 'Min 8 characters').required('Password is required'),
  fullName: Yup.string().required('Full name is required'),
  email: Yup.string().email('Invalid email').nullable(),
  roles: Yup.array().min(1, 'Select at least one role'),
})

const UsersPage = () => {
  const { user } = useAuth()
  const [users, setUsers] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)
  const [showCreateModal, setShowCreateModal] = useState(false)
  const [showRoleModal, setShowRoleModal] = useState(false)
  const [selectedUser, setSelectedUser] = useState(null)
  const [submitting, setSubmitting] = useState(false)

  const loadUsers = async () => {
    setLoading(true)
    setError(null)
    try {
      const response = await userService.list()
      setUsers(response)
    } catch (err) {
      console.error('Failed to load users', err)
      setError(err)
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    loadUsers()
  }, [])

  const columns = useMemo(() => [
    { key: 'username', label: 'Username' },
    { key: 'fullName', label: 'Full Name' },
    { key: 'email', label: 'Email' },
    {
      key: 'roles',
      label: 'Roles',
      render: (row) => (
        <div className="d-flex flex-wrap gap-1">
          {row.roles?.map((role) => (
            <Badge bg="secondary" key={role}>
              {role.replace('_', ' ')}
            </Badge>
          ))}
        </div>
      ),
    },
    {
      key: 'active',
      label: 'Status',
      render: (row) => (
        <Badge bg={row.active ? 'success' : 'danger'}>{row.active ? 'Active' : 'Inactive'}</Badge>
      ),
    },
  ], [])

  const handleToggleStatus = async (targetUser) => {
    try {
      const updated = await userService.updateStatus(targetUser.id, !targetUser.active)
      setUsers((prev) => prev.map((u) => (u.id === updated.id ? updated : u)))
    } catch (err) {
      console.error('Failed to toggle user status', err)
    }
  }

  const handleRolesUpdate = async (roles) => {
    if (!selectedUser) return
    setSubmitting(true)
    try {
      const updated = await userService.updateRoles(selectedUser.id, roles)
      setUsers((prev) => prev.map((u) => (u.id === updated.id ? updated : u)))
      setShowRoleModal(false)
      setSelectedUser(null)
    } catch (err) {
      console.error('Failed to update roles', err)
    } finally {
      setSubmitting(false)
    }
  }

  const handleCreateUser = async (values, { resetForm }) => {
    setSubmitting(true)
    try {
      await authService.register(values)
      await loadUsers()
      resetForm()
      setShowCreateModal(false)
    } catch (err) {
      console.error('Failed to create user', err)
      setError(err)
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <div>
      <div className="page-header">
        <h1 className="page-title">User & Access Management</h1>
        <Button onClick={() => setShowCreateModal(true)}>
          <ShieldPlus size={16} className="me-2" /> Invite User
        </Button>
      </div>

      {error && <Alert variant="danger">Problem loading users. Try again.</Alert>}

      <Card className="border-0 shadow-sm">
        <Card.Body>
          <EntityTable
            columns={columns}
            data={users}
            onEdit={(row) => {
              setSelectedUser(row)
              setShowRoleModal(true)
            }}
            editLabel="Roles"
            onDelete={(row) => handleToggleStatus(row)}
            deleteLabel="Toggle Status"
          />
          {loading && <div className="text-muted small">Loading...</div>}
          <div className="text-muted small mt-2">Use Edit to manage roles, Delete to toggle active status.</div>
        </Card.Body>
      </Card>

      <FormModal
        title="Invite New User"
        show={showCreateModal}
        onHide={() => setShowCreateModal(false)}
        onSubmit={() => document.getElementById('user-create-submit').click()}
        submitting={submitting}
        submitLabel="Create"
      >
        <Formik
          initialValues={{ username: '', password: '', fullName: '', email: '', phone: '', roles: ['VIEWER'] }}
          validationSchema={registerSchema}
          onSubmit={handleCreateUser}
        >
          {({ handleSubmit: formSubmit, values, setFieldValue }) => (
            <FormikForm onSubmit={formSubmit}>
              <FormTextInput name="fullName" label="Full Name" />
              <FormTextInput name="username" label="Username" />
              <FormTextInput name="password" label="Password" type="password" />
              <FormTextInput name="email" label="Email" />
              <FormTextInput name="phone" label="Phone" />
              <Form.Group className="mb-3">
                <Form.Label>Roles</Form.Label>
                <div className="d-flex flex-wrap gap-2">
                  {roleOptions.map((role) => (
                    <Form.Check
                      key={role}
                      type="checkbox"
                      label={role}
                      checked={values.roles.includes(role)}
                      onChange={(e) => {
                        if (e.target.checked) {
                          setFieldValue('roles', [...values.roles, role])
                        } else {
                          setFieldValue('roles', values.roles.filter((r) => r !== role))
                        }
                      }}
                    />
                  ))}
                </div>
              </Form.Group>
              <button type="submit" id="user-create-submit" className="d-none" />
            </FormikForm>
          )}
        </Formik>
      </FormModal>

      <FormModal
        title={`Update Roles — ${selectedUser?.username ?? ''}`}
        show={showRoleModal}
        onHide={() => {
          setShowRoleModal(false)
          setSelectedUser(null)
        }}
        onSubmit={() => document.getElementById('role-update-submit').click()}
        submitting={submitting}
        submitLabel="Update"
      >
        {selectedUser && (
          <Formik
            initialValues={{ roles: selectedUser.roles || [] }}
            enableReinitialize
            onSubmit={(values) => handleRolesUpdate(values.roles)}
          >
            {({ handleSubmit: formSubmit, values, setFieldValue }) => (
              <FormikForm onSubmit={formSubmit}>
                <Form.Label>Select Roles</Form.Label>
                <div className="d-flex flex-wrap gap-2 mb-3">
                  {roleOptions.map((role) => (
                    <Form.Check
                      key={role}
                      type="checkbox"
                      label={role}
                      checked={values.roles.includes(role)}
                      disabled={selectedUser.username === user?.username && role === 'ADMIN'}
                      onChange={(e) => {
                        if (e.target.checked) {
                          setFieldValue('roles', [...values.roles, role])
                        } else {
                          setFieldValue('roles', values.roles.filter((r) => r !== role))
                        }
                      }}
                    />
                  ))}
                </div>
                <button type="submit" id="role-update-submit" className="d-none" />
              </FormikForm>
            )}
          </Formik>
        )}
      </FormModal>
    </div>
  )
}

export default UsersPage
