import { Formik, Form } from 'formik'
import * as Yup from 'yup'
import { Alert, Button, Card, Col, Container, Row } from 'react-bootstrap'
import { useState } from 'react'
import { useLocation, useNavigate, Navigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext.jsx'
import FormTextInput from '../components/forms/FormTextInput.jsx'

const validationSchema = Yup.object({
  username: Yup.string().required('Username is required'),
  password: Yup.string().required('Password is required'),
})

const LoginPage = () => {
  const { login, isAuthenticated } = useAuth()
  const navigate = useNavigate()
  const location = useLocation()
  const [error, setError] = useState(null)

  if (isAuthenticated) {
    return <Navigate to="/" replace />
  }

  return (
    <Container fluid className="vh-100 d-flex align-items-center justify-content-center bg-light">
      <Row className="w-100 justify-content-center">
        <Col xs={11} md={6} lg={4}>
          <Card className="shadow-sm">
            <Card.Body className="p-4">
              <div className="mb-4 text-center">
                <h2 className="fw-semibold">Goat Farm Management</h2>
                <p className="text-muted">Sign in to manage farm operations</p>
              </div>
              {error && (
                <Alert variant="danger" onClose={() => setError(null)} dismissible>
                  {error}
                </Alert>
              )}
              <Formik
                initialValues={{ username: '', password: '' }}
                validationSchema={validationSchema}
                onSubmit={async (values, { setSubmitting }) => {
                  setError(null)
                  try {
                    await login(values)
                    const redirectTo = location.state?.from?.pathname || '/'
                    navigate(redirectTo, { replace: true })
                  } catch (err) {
                    setError(err.response?.data?.message || 'Invalid credentials')
                  } finally {
                    setSubmitting(false)
                  }
                }}
              >
                {({ handleSubmit, isSubmitting }) => (
                  <Form onSubmit={handleSubmit}>
                    <FormTextInput name="username" label="Username" placeholder="Enter username" autoFocus />
                    <FormTextInput name="password" label="Password" placeholder="Enter password" type="password" />
                    <div className="d-grid mt-4">
                      <Button type="submit" disabled={isSubmitting}>
                        {isSubmitting ? 'Signing in...' : 'Sign In'}
                      </Button>
                    </div>
                    <div className="text-center text-muted small mt-3">
                      Default admin user: admin / ChangeMe@123
                    </div>
                  </Form>
                )}
              </Formik>
            </Card.Body>
          </Card>
        </Col>
      </Row>
    </Container>
  )
}

export default LoginPage
