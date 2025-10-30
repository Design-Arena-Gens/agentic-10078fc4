import PropTypes from 'prop-types'
import { Card } from 'react-bootstrap'

const StatCard = ({ title, value, subtitle, icon: Icon, variant = 'primary' }) => (
  <Card className={`border-0 shadow-sm bg-${variant} text-white`}>
    <Card.Body>
      <div className="d-flex justify-content-between align-items-start">
        <div>
          <Card.Title className="text-uppercase small mb-1 opacity-75">{title}</Card.Title>
          <h3 className="mb-0">{value}</h3>
          {subtitle && <small className="opacity-75">{subtitle}</small>}
        </div>
        {Icon && <Icon size={32} className="opacity-50" />}
      </div>
    </Card.Body>
  </Card>
)

StatCard.propTypes = {
  title: PropTypes.string.isRequired,
  value: PropTypes.oneOfType([PropTypes.string, PropTypes.number]).isRequired,
  subtitle: PropTypes.string,
  icon: PropTypes.elementType,
  variant: PropTypes.string,
}

export default StatCard
