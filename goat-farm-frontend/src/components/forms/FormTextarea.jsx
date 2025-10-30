import PropTypes from 'prop-types'
import { useField } from 'formik'
import { Form } from 'react-bootstrap'

const FormTextarea = ({ label, rows = 3, ...props }) => {
  const [field, meta] = useField(props)
  const isInvalid = meta.touched && !!meta.error

  return (
    <Form.Group className="mb-3">
      {label && <Form.Label>{label}</Form.Label>}
      <Form.Control as="textarea" rows={rows} {...field} {...props} isInvalid={isInvalid} />
      <Form.Control.Feedback type="invalid">{meta.error}</Form.Control.Feedback>
    </Form.Group>
  )
}

FormTextarea.propTypes = {
  label: PropTypes.string,
  rows: PropTypes.number,
  name: PropTypes.string.isRequired,
}

export default FormTextarea
