import { useEffect, useMemo, useState } from 'react'
import { Alert, Badge, Button, Card } from 'react-bootstrap'
import { Formik, Form } from 'formik'
import * as Yup from 'yup'
import { Download, Plus } from 'lucide-react'
import breedingService from '../services/breedingService.js'
import goatService from '../services/goatService.js'
import useCrud from '../hooks/useCrud.js'
import EntityTable from '../components/tables/EntityTable.jsx'
import FormModal from '../components/modals/FormModal.jsx'
import FormSelectInput from '../components/forms/FormSelectInput.jsx'
import FormDateInput from '../components/forms/FormDateInput.jsx'
import FormTextInput from '../components/forms/FormTextInput.jsx'
import FormTextarea from '../components/forms/FormTextarea.jsx'
import { exportToPdf, exportToXlsx } from '../utils/exportUtils.js'

const breedingSchema = Yup.object({
  doeId: Yup.number().required('Doe is required'),
  buckId: Yup.number().required('Buck is required'),
  breedingDate: Yup.date().required('Breeding date is required'),
  expectedKiddingDate: Yup.date().nullable(),
  actualKiddingDate: Yup.date().nullable(),
  offspringCount: Yup.number().nullable(),
})

const BreedingPage = () => {
  const { items, loading, error, createItem, updateItem, deleteItem } = useCrud(breedingService)
  const [showModal, setShowModal] = useState(false)
  const [editing, setEditing] = useState(null)
  const [goats, setGoats] = useState([])
  const [submitting, setSubmitting] = useState(false)

  useEffect(() => {
    goatService.list().then(setGoats).catch((err) => console.error('Failed to load goats', err))
  }, [])

  const doeOptions = useMemo(() => goats.filter((goat) => goat.gender === 'FEMALE').map((goat) => ({ value: goat.id, label: `${goat.tagId} (${goat.breed})` })), [goats])
  const buckOptions = useMemo(() => goats.filter((goat) => goat.gender === 'MALE').map((goat) => ({ value: goat.id, label: `${goat.tagId} (${goat.breed})` })), [goats])

  const columns = useMemo(() => [
    { key: 'doeTagId', label: 'Doe' },
    { key: 'buckTagId', label: 'Buck' },
    {
      key: 'breedingDate',
      label: 'Service Date',
      render: (row) => new Date(row.breedingDate).toLocaleDateString(),
      exportAccessor: (row) => new Date(row.breedingDate).toLocaleDateString(),
    },
    {
      key: 'expectedKiddingDate',
      label: 'Expected Kidding',
      render: (row) => (row.expectedKiddingDate ? new Date(row.expectedKiddingDate).toLocaleDateString() : '—'),
      exportAccessor: (row) => (row.expectedKiddingDate ? new Date(row.expectedKiddingDate).toLocaleDateString() : ''),
    },
    {
      key: 'offspringCount',
      label: 'Kids',
      render: (row) => (row.offspringCount ?? 'Pending'),
      exportAccessor: (row) => row.offspringCount ?? '',
    },
    {
      key: 'outcome',
      label: 'Outcome',
      render: (row) => (row.outcome ? <Badge bg="success">{row.outcome}</Badge> : <Badge bg="secondary">In Progress</Badge>),
      exportAccessor: (row) => row.outcome ?? 'In Progress',
    },
  ], [])

  const initialValues = editing || {
    doeId: '',
    buckId: '',
    breedingDate: '',
    expectedKiddingDate: '',
    actualKiddingDate: '',
    offspringCount: '',
    outcome: '',
    remarks: '',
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
      console.error('Failed to save breeding record', err)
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
        <h1 className="page-title">Breeding Management</h1>
        <div className="d-flex gap-2">
          <Button variant="outline-secondary" onClick={() => exportToXlsx(mappedRows, 'breeding-records')}>
            <Download size={16} className="me-2" /> Excel
          </Button>
          <Button variant="outline-secondary" onClick={() => exportToPdf(exportColumns, items, 'breeding-records')}>
            <Download size={16} className="me-2" /> PDF
          </Button>
          <Button onClick={() => setShowModal(true)}>
            <Plus size={16} className="me-2" /> Schedule Service
          </Button>
        </div>
      </div>

      <Card className="border-0 shadow-sm">
        <Card.Body>
          {error && <Alert variant="danger">Failed to load breeding records</Alert>}
          <EntityTable
            columns={columns}
            data={items}
            onEdit={(item) => {
              setEditing({
                ...item,
                breedingDate: item.breedingDate,
                expectedKiddingDate: item.expectedKiddingDate || '',
                actualKiddingDate: item.actualKiddingDate || '',
              })
              setShowModal(true)
            }}
            onDelete={(item) => deleteItem(item.id)}
          />
          {loading && <div className="text-muted small">Loading...</div>}
        </Card.Body>
      </Card>

      <FormModal
        title={editing ? 'Update Breeding Record' : 'New Breeding Record'}
        show={showModal}
        onHide={() => {
          setShowModal(false)
          setEditing(null)
        }}
        onSubmit={() => document.getElementById('breeding-form-submit').click()}
        submitting={submitting}
      >
        <Formik initialValues={initialValues} validationSchema={breedingSchema} enableReinitialize onSubmit={handleSubmit}>
          {({ handleSubmit: formSubmit }) => (
            <Form onSubmit={formSubmit}>
              <FormSelectInput name="doeId" label="Doe" options={doeOptions} />
              <FormSelectInput name="buckId" label="Buck" options={buckOptions} />
              <FormDateInput name="breedingDate" label="Service Date" />
              <FormDateInput name="expectedKiddingDate" label="Expected Kidding Date" />
              <FormDateInput name="actualKiddingDate" label="Actual Kidding Date" />
              <FormTextInput name="offspringCount" label="Kids Born" type="number" />
              <FormTextInput name="outcome" label="Outcome" placeholder="Twins, Healthy" />
              <FormTextarea name="remarks" label="Remarks" rows={3} />
              <button type="submit" id="breeding-form-submit" className="d-none" />
            </Form>
          )}
        </Formik>
      </FormModal>
    </div>
  )
}

export default BreedingPage
