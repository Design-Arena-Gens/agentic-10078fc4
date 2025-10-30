import { useEffect, useMemo, useState } from 'react'
import { Alert, Badge, Button, Card } from 'react-bootstrap'
import { Formik, Form } from 'formik'
import * as Yup from 'yup'
import { Download, Plus } from 'lucide-react'
import healthService from '../services/healthService.js'
import goatService from '../services/goatService.js'
import useCrud from '../hooks/useCrud.js'
import EntityTable from '../components/tables/EntityTable.jsx'
import FormModal from '../components/modals/FormModal.jsx'
import FormSelectInput from '../components/forms/FormSelectInput.jsx'
import FormDateInput from '../components/forms/FormDateInput.jsx'
import FormTextarea from '../components/forms/FormTextarea.jsx'
import FormTextInput from '../components/forms/FormTextInput.jsx'
import { exportToPdf, exportToXlsx } from '../utils/exportUtils.js'

const healthSchema = Yup.object({
  goatId: Yup.number().required('Animal is required'),
  eventDate: Yup.date().required('Event date is required'),
  eventType: Yup.string().required('Event type is required'),
  description: Yup.string().required('Description is required'),
  cost: Yup.number().nullable(),
})

const eventTypeOptions = [
  'VACCINATION',
  'TREATMENT',
  'DEWORMING',
  'CHECKUP',
  'SURGERY',
  'OTHER',
].map((value) => ({ value, label: value.charAt(0) + value.slice(1).toLowerCase() }))

const HealthPage = () => {
  const { items, loading, error, createItem, updateItem, deleteItem } = useCrud(healthService)
  const [goats, setGoats] = useState([])
  const [showModal, setShowModal] = useState(false)
  const [editing, setEditing] = useState(null)
  const [submitting, setSubmitting] = useState(false)

  useEffect(() => {
    goatService.list().then(setGoats).catch((err) => console.error('Failed to load goats', err))
  }, [])

  const goatOptions = useMemo(() => goats.map((goat) => ({ value: goat.id, label: `${goat.tagId} (${goat.breed})` })), [goats])

  const columns = useMemo(() => [
    { key: 'goatTagId', label: 'Animal', exportAccessor: (row) => row.goatTagId },
    {
      key: 'eventDate',
      label: 'Date',
      render: (row) => new Date(row.eventDate).toLocaleDateString(),
      exportAccessor: (row) => new Date(row.eventDate).toLocaleDateString(),
    },
    {
      key: 'eventType',
      label: 'Type',
      render: (row) => <Badge bg="primary">{row.eventType}</Badge>,
      exportAccessor: (row) => row.eventType,
    },
    { key: 'description', label: 'Description' },
    { key: 'medication', label: 'Medication' },
    { key: 'veterinarian', label: 'Veterinarian' },
    { key: 'cost', label: 'Cost (₹)' },
  ], [])

  const initialValues = editing || {
    goatId: '',
    eventDate: '',
    eventType: 'VACCINATION',
    description: '',
    medication: '',
    veterinarian: '',
    cost: '',
    outcome: '',
  }

  const handleSubmit = async (values) => {
    setSubmitting(true)
    try {
      if (editing) {
        await updateItem(editing.id, values)
      } else {
        await createItem(values)
      }
      setShowModal(false)
      setEditing(null)
    } catch (err) {
      console.error('Failed to save health record', err)
    } finally {
      setSubmitting(false)
    }
  }

  const mappedRows = useMemo(() => items.map((item) => columns.reduce((acc, column) => {
    const value = column.exportAccessor ? column.exportAccessor(item) : item[column.key]
    acc[column.label] = value ?? ''
    return acc
  }, {})), [items, columns])

  const exportColumns = useMemo(() => columns.map((column) => ({
    label: column.label,
    accessor: (row) => (column.exportAccessor ? column.exportAccessor(row) : row[column.key] ?? ''),
  })), [columns])

  return (
    <div>
      <div className="page-header">
        <h1 className="page-title">Health & Vaccination</h1>
        <div className="d-flex gap-2">
          <Button variant="outline-secondary" onClick={() => exportToXlsx(mappedRows, 'health-records')}>
            <Download size={16} className="me-2" /> Excel
          </Button>
          <Button variant="outline-secondary" onClick={() => exportToPdf(exportColumns, items, 'health-records')}>
            <Download size={16} className="me-2" /> PDF
          </Button>
          <Button onClick={() => setShowModal(true)}>
            <Plus size={16} className="me-2" /> Record Event
          </Button>
        </div>
      </div>

      <Card className="border-0 shadow-sm">
        <Card.Body>
          {error && <Alert variant="danger">Failed to load health records</Alert>}
          <EntityTable
            columns={columns}
            data={items}
            onEdit={(item) => {
              setEditing({ ...item })
              setShowModal(true)
            }}
            onDelete={(item) => deleteItem(item.id)}
          />
          {loading && <div className="text-muted small">Loading...</div>}
        </Card.Body>
      </Card>

      <FormModal
        title={editing ? 'Update Health Event' : 'New Health Event'}
        show={showModal}
        onHide={() => {
          setShowModal(false)
          setEditing(null)
        }}
        onSubmit={() => document.getElementById('health-form-submit').click()}
        submitting={submitting}
      >
        <Formik initialValues={initialValues} validationSchema={healthSchema} enableReinitialize onSubmit={handleSubmit}>
          {({ handleSubmit: formSubmit }) => (
            <Form onSubmit={formSubmit}>
              <FormSelectInput name="goatId" label="Animal" options={goatOptions} />
              <FormDateInput name="eventDate" label="Event Date" />
              <FormSelectInput name="eventType" label="Event Type" options={eventTypeOptions} />
              <FormTextarea name="description" label="Description" rows={3} />
              <FormTextInput name="medication" label="Medication" />
              <FormTextInput name="veterinarian" label="Veterinarian" />
              <FormTextInput name="cost" label="Cost (₹)" type="number" />
              <FormTextInput name="outcome" label="Outcome" />
              <button type="submit" id="health-form-submit" className="d-none" />
            </Form>
          )}
        </Formik>
      </FormModal>
    </div>
  )
}

export default HealthPage
