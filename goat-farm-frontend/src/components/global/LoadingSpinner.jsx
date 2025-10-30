import { Spinner } from 'react-bootstrap'

const LoadingSpinner = ({ message = 'Loading...' }) => (
  <div className="d-flex flex-column align-items-center justify-content-center py-5">
    <Spinner animation="border" role="status" />
    <span className="mt-3 text-muted">{message}</span>
  </div>
)

export default LoadingSpinner
