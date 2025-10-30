import { useMemo, useState } from 'react'
import { Alert, Badge, Button, Card } from 'react-bootstrap'
import { Plus, Download } from 'lucide-react'
import { Formik, Form } from 'formik'
import * as Yup from 'yup'
import goatService from '../services/goatService.js'
import useCrud from '../hooks/useCrud.js'
import EntityTable from '../components/tables/EntityTable.jsx'
import FormModal from '../components/modals/FormModal.jsx'
import FormTextInput from '../components/forms/FormTextInput.jsx'
import FormSelectInput from '../components/forms/FormSelectInput.jsx'
import FormDateInput from '../components/forms/FormDateInput.jsx'
import FormTextarea from '../components/forms/FormTextarea.jsx'
import { exportToPdf, exportToXlsx } from '../utils/exportUtils.js'

const goatSchema = Yup.object({
  tagId: Yup.string().required('Tag is required'),
  breed: Yup.string().required('Breed is required'),
  gender: Yup.string().required('Gender is required'),
  birthDate: Yup.date().nullable(),
  weightKg: Yup.number().nullable(),
  status: Yup.string().required('Status is required'),
})

const genderOptions = [
  { value: 'MALE', label: 'Male' },
  { value: 'FEMALE', label: 'Female' },
]

const statusOptions = [
  'ACTIVE',
  'PREGNANT',
  'LACTATING',
  'SOLD',
  'DECEASED',
  'SICK',
  'QUARANTINE',
].map((value) => ({ value, label: value.charAt(0) + value.slice(1).toLowerCase() }))

const GoatsPage = () => {
  const { items, loading, error, createItem, updateItem, deleteItem } = useCrud(goatService)
  const [showModal, setShowModal] = useState(false)
  const [editing, setEditing] = useState(null)
  const [submitting, setSubmitting] = useState(false)

  const columns = useMemo(() => [
    { key: 'tagId', label: 'Tag ID' },
    { key: 'breed', label: 'Breed' },
    { key: 'gender', label: 'Gender' },
    {
      key: 'status',
      label: 'Status',
      render: (row) => <Badge bg="info">{row.status}</Badge>,
      exportAccessor: (row) => row.status,
    },
    { key: 'location', label: 'Location' },
    {
      key: 'birthDate',
      label: 'Birth Date',
      render: (row) => (row.birthDate ? new Date(row.birthDate).toLocaleDateString() : '—'),
      exportAccessor: (row) => (row.birthDate ? new Date(row.birthDate).toLocaleDateString() : ''),
    },
  ], [])

  const initialValues = editing || {
    tagId: '',
    breed: '',
    gender: '',
    birthDate: '',
    weightKg: '',
    status: 'ACTIVE',
    sireTagId: '',
    damTagId: '',
    location: '',
    notes: '',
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
      console.error('Failed to save goat', err)
    } finally {
      setSubmitting(false)
    }
  }

  const mappedRows = useMemo(() => items.map((item) =>
    columns.reduce((acc, column) => {
      const value = column.exportAccessor ? column.exportAccessor(item) : item[column.key]
      acc[column.label] = value ?? ''
      return acc
    }, {}),
  ), [items, columns])

  const handleExportXlsx = () => {
    exportToXlsx(mappedRows, 'goats')
  }

  const handleExportPdf = () => {
    const pdfColumns = columns.map((col) => ({
      label: col.label,
      accessor: (row) => (col.exportAccessor ? col.exportAccessor(row) : row[col.key] ?? ''),
    }))
    exportToPdf(pdfColumns, items, 'goats')
  }

  return (
    <div>
      <div className="page-header">
        <h1 className="page-title">Herd Management</h1>
        <div className="d-flex gap-2">
          <Button variant="outline-secondary" onClick={handleExportXlsx}>
            <Download size={16} className="me-2" /> Excel
          </Button>
          <Button variant="outline-secondary" onClick={handleExportPdf}>
            <Download size={16} className="me-2" /> PDF
          </Button>
          <Button onClick={() => setShowModal(true)}>
            <Plus size={16} className="me-2" /> Add Goat
          </Button>
        </div>
      </div>

      <Card className="border-0 shadow-sm">
        <Card.Body>
          {error && <Alert variant="danger">Failed to load herd data</Alert>}
          <EntityTable
            columns={columns}
            data={items}
            onEdit={(item) => {
              setEditing(item)
              setShowModal(true)
            }}
            onDelete={(item) => deleteItem(item.id)}
          />
          {loading && <div className="text-muted small">Loading...</div>}
        </Card.Body>
      </Card>

      <FormModal
        title={editing ? 'Edit Goat' : 'Add Goat'}
        show={showModal}
        onHide={() => {
          setShowModal(false)
          setEditing(null)
        }}
        onSubmit={() => document.getElementById('goat-form-submit').click()}
        submitting={submitting}
      >
        <Formik initialValues={initialValues} validationSchema={goatSchema} enableReinitialize onSubmit={handleSubmit}>
          {({ handleSubmit: formSubmit }) => (
            <Form onSubmit={formSubmit}>
              <FormTextInput name="tagId" label="Tag ID" placeholder="GF-001" />
              <FormTextInput name="breed" label="Breed" placeholder="Barbari" />
              <FormSelectInput name="gender" label="Gender" options={genderOptions} />
              <FormSelectInput name="status" label="Status" options={statusOptions} />
              <FormDateInput name="birthDate" label="Birth Date" />
              <FormTextInput name="weightKg" label="Weight (kg)" type="number" placeholder="32" />
              <FormTextInput name="location" label="Location" placeholder="Barn A" />
              <FormTextInput name="sireTagId" label="Sire Tag" placeholder="GF-BOER-01" />
              <FormTextInput name="damTagId" label="Dam Tag" placeholder="GF-BAR-12" />
              <FormTextarea name="notes" label="Notes" rows={3} />
              <button type="submit" id="goat-form-submit" className="d-none" />
            </Form>
          )}
        </Formik>
      </FormModal>
    </div>
  )
}

export default GoatsPage
