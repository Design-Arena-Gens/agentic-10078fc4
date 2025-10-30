import PropTypes from 'prop-types'
import { Table, Button } from 'react-bootstrap'

const EntityTable = ({ columns, data, onEdit, onDelete, editLabel = 'Edit', deleteLabel = 'Delete' }) => (
  <div className="table-responsive">
    <Table hover className="align-middle">
      <thead className="table-light">
        <tr>
          {columns.map((column) => (
            <th key={column.key}>{column.label}</th>
          ))}
          {(onEdit || onDelete) && <th className="text-end">Actions</th>}
        </tr>
      </thead>
      <tbody>
        {data.length === 0 && (
          <tr>
            <td colSpan={columns.length + 1} className="text-center text-muted py-4">
              No records found
            </td>
          </tr>
        )}
        {data.map((item) => (
          <tr key={item.id}>
            {columns.map((column) => (
              <td key={column.key}>{column.render ? column.render(item) : item[column.key]}</td>
            ))}
            {(onEdit || onDelete) && (
              <td className="text-end">
                {onEdit && (
                  <Button variant="outline-primary" size="sm" className={onDelete ? 'me-2' : ''} onClick={() => onEdit(item)}>
                    {editLabel}
                  </Button>
                )}
                {onDelete && (
                  <Button variant="outline-danger" size="sm" onClick={() => onDelete(item)}>
                    {deleteLabel}
                  </Button>
                )}
              </td>
            )}
          </tr>
        ))}
      </tbody>
    </Table>
  </div>
)

EntityTable.propTypes = {
  columns: PropTypes.arrayOf(PropTypes.shape({
    key: PropTypes.string.isRequired,
    label: PropTypes.string.isRequired,
    render: PropTypes.func,
  })).isRequired,
  data: PropTypes.arrayOf(PropTypes.object).isRequired,
  onEdit: PropTypes.func,
  onDelete: PropTypes.func,
  editLabel: PropTypes.string,
  deleteLabel: PropTypes.string,
}

export default EntityTable
