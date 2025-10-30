import PropTypes from 'prop-types'
import { Modal, Button } from 'react-bootstrap'

const FormModal = ({ title, show, onHide, onSubmit, submitLabel = 'Save', children, submitting }) => (
  <Modal show={show} onHide={onHide} centered>
    <Modal.Header closeButton>
      <Modal.Title>{title}</Modal.Title>
    </Modal.Header>
    <Modal.Body>{children}</Modal.Body>
    <Modal.Footer>
      <Button variant="secondary" onClick={onHide} disabled={submitting}>
        Cancel
      </Button>
      <Button variant="primary" onClick={onSubmit} disabled={submitting}>
        {submitting ? 'Saving...' : submitLabel}
      </Button>
    </Modal.Footer>
  </Modal>
)

FormModal.propTypes = {
  title: PropTypes.string.isRequired,
  show: PropTypes.bool.isRequired,
  onHide: PropTypes.func.isRequired,
  onSubmit: PropTypes.func.isRequired,
  submitLabel: PropTypes.string,
  children: PropTypes.node.isRequired,
  submitting: PropTypes.bool,
}

export default FormModal
