import PropTypes from 'prop-types'
import { useField } from 'formik'
import { Form } from 'react-bootstrap'

const FormDateInput = ({ label, ...props }) => {
  const [field, meta] = useField(props)
  const isInvalid = meta.touched && !!meta.error

  return (
    <Form.Group className="mb-3">
      {label && <Form.Label>{label}</Form.Label>}
      <Form.Control type="date" {...field} {...props} isInvalid={isInvalid} />
      <Form.Control.Feedback type="invalid">{meta.error}</Form.Control.Feedback>
    </Form.Group>
  )
}

FormDateInput.propTypes = {
  label: PropTypes.string,
  name: PropTypes.string.isRequired,
}

export default FormDateInput
