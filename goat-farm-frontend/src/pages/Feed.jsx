import { useEffect, useMemo, useState } from 'react'
import { Alert, Badge, Button, Card } from 'react-bootstrap'
import { Formik, Form } from 'formik'
import * as Yup from 'yup'
import { Download, Plus } from 'lucide-react'
import feedService from '../services/feedService.js'
import goatService from '../services/goatService.js'
import useCrud from '../hooks/useCrud.js'
import EntityTable from '../components/tables/EntityTable.jsx'
import FormModal from '../components/modals/FormModal.jsx'
import FormSelectInput from '../components/forms/FormSelectInput.jsx'
import FormDateInput from '../components/forms/FormDateInput.jsx'
import FormTextInput from '../components/forms/FormTextInput.jsx'
import FormTextarea from '../components/forms/FormTextarea.jsx'
import { exportToPdf, exportToXlsx } from '../utils/exportUtils.js'

const feedSchema = Yup.object({
  goatId: Yup.number().nullable(),
  category: Yup.string().required('Category is required'),
  feedName: Yup.string().required('Feed name is required'),
  scheduleDate: Yup.date().required('Schedule date is required'),
  timeOfDay: Yup.string().nullable(),
  quantityKg: Yup.number().nullable(),
})

const categoryOptions = [
  'GREEN_FODDER',
  'DRY_FODDER',
  'CONCENTRATE',
  'MINERAL_MIX',
  'SUPPLEMENT',
  'WATER',
].map((value) => ({ value, label: value.replaceAll('_', ' ') }))

const FeedPage = () => {
  const { items, loading, error, createItem, updateItem, deleteItem } = useCrud(feedService)
  const [goats, setGoats] = useState([])
  const [showModal, setShowModal] = useState(false)
  const [editing, setEditing] = useState(null)
  const [submitting, setSubmitting] = useState(false)

  useEffect(() => {
    goatService.list().then(setGoats).catch((err) => console.error('Failed to load goats', err))
  }, [])

  const goatOptions = useMemo(() => goats.map((goat) => ({ value: goat.id, label: `${goat.tagId} (${goat.breed})` })), [goats])

  const columns = useMemo(() => [
    {
      key: 'goatTagId',
      label: 'Animal',
      render: (row) => row.goatTagId || 'Herd',
      exportAccessor: (row) => row.goatTagId || 'Herd',
    },
    {
      key: 'category',
      label: 'Category',
      render: (row) => <Badge bg="secondary">{row.category.replaceAll('_', ' ')}</Badge>,
      exportAccessor: (row) => row.category.replaceAll('_', ' '),
    },
    { key: 'feedName', label: 'Feed' },
    {
      key: 'scheduleDate',
      label: 'Schedule',
      render: (row) => new Date(row.scheduleDate).toLocaleDateString(),
      exportAccessor: (row) => new Date(row.scheduleDate).toLocaleDateString(),
    },
    { key: 'timeOfDay', label: 'Time' },
    { key: 'quantityKg', label: 'Quantity (kg)' },
  ], [])

  const initialValues = editing || {
    goatId: '',
    category: 'GREEN_FODDER',
    feedName: '',
    scheduleDate: '',
    timeOfDay: '',
    quantityKg: '',
    unit: '',
    notes: '',
  }

  const handleSubmit = async (values) => {
    setSubmitting(true)
    try {
      const payload = { ...values, goatId: values.goatId || null }
      if (editing) {
        await updateItem(editing.id, payload)
      } else {
        await createItem(payload)
      }
      setShowModal(false)
      setEditing(null)
    } catch (err) {
      console.error('Failed to save feed schedule', err)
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
        <h1 className="page-title">Feed & Nutrition</h1>
        <div className="d-flex gap-2">
          <Button variant="outline-secondary" onClick={() => exportToXlsx(mappedRows, 'feed-schedules')}>
            <Download size={16} className="me-2" /> Excel
          </Button>
          <Button variant="outline-secondary" onClick={() => exportToPdf(exportColumns, items, 'feed-schedules')}>
            <Download size={16} className="me-2" /> PDF
          </Button>
          <Button onClick={() => setShowModal(true)}>
            <Plus size={16} className="me-2" /> Schedule Feed
          </Button>
        </div>
      </div>

      <Card className="border-0 shadow-sm">
        <Card.Body>
          {error && <Alert variant="danger">Failed to load feed schedules</Alert>}
          <EntityTable
            columns={columns}
            data={items}
            onEdit={(item) => {
              setEditing({
                ...item,
                goatId: item.goatId || '',
              })
              setShowModal(true)
            }}
            onDelete={(item) => deleteItem(item.id)}
          />
          {loading && <div className="text-muted small">Loading...</div>}
        </Card.Body>
      </Card>

      <FormModal
        title={editing ? 'Update Feed Schedule' : 'New Feed Schedule'}
        show={showModal}
        onHide={() => {
          setShowModal(false)
          setEditing(null)
        }}
        onSubmit={() => document.getElementById('feed-form-submit').click()}
        submitting={submitting}
      >
        <Formik initialValues={initialValues} validationSchema={feedSchema} enableReinitialize onSubmit={handleSubmit}>
          {({ handleSubmit: formSubmit }) => (
            <Form onSubmit={formSubmit}>
              <FormSelectInput name="goatId" label="Animal" options={[{ value: '', label: 'All Herd' }, ...goatOptions]} allowEmpty />
              <FormSelectInput name="category" label="Category" options={categoryOptions} />
              <FormTextInput name="feedName" label="Feed" placeholder="Lucerne, Pellets" />
              <FormDateInput name="scheduleDate" label="Schedule Date" />
              <FormTextInput name="timeOfDay" label="Time" placeholder="07:00" />
              <FormTextInput name="quantityKg" label="Quantity (kg)" type="number" />
              <FormTextInput name="unit" label="Unit" placeholder="Kg" />
              <FormTextarea name="notes" label="Notes" rows={3} />
              <button type="submit" id="feed-form-submit" className="d-none" />
            </Form>
          )}
        </Formik>
      </FormModal>
    </div>
  )
}

export default FeedPage
