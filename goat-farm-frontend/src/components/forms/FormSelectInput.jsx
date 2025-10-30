import PropTypes from 'prop-types'
import { useField } from 'formik'
import { Form } from 'react-bootstrap'

const FormSelectInput = ({ label, options, placeholder = 'Select...', allowEmpty = false, ...props }) => {
  const [field, meta] = useField(props)
  const isInvalid = meta.touched && !!meta.error

  return (
    <Form.Group className="mb-3">
      {label && <Form.Label>{label}</Form.Label>}
      <Form.Select {...field} {...props} isInvalid={isInvalid}>
        <option value="" disabled={!allowEmpty}>
          {placeholder}
        </option>
        {options.map((option) => (
          <option key={option.value} value={option.value}>
            {option.label}
          </option>
        ))}
      </Form.Select>
      <Form.Control.Feedback type="invalid">{meta.error}</Form.Control.Feedback>
    </Form.Group>
  )
}

FormSelectInput.propTypes = {
  label: PropTypes.string,
  placeholder: PropTypes.string,
  options: PropTypes.arrayOf(PropTypes.shape({
    value: PropTypes.oneOfType([PropTypes.string, PropTypes.number]).isRequired,
    label: PropTypes.string.isRequired,
  })).isRequired,
  allowEmpty: PropTypes.bool,
  name: PropTypes.string.isRequired,
}

export default FormSelectInput
