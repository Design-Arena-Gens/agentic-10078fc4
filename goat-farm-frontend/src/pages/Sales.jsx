import { useEffect, useMemo, useState } from 'react'
import { Alert, Button, Card } from 'react-bootstrap'
import { Formik, Form } from 'formik'
import * as Yup from 'yup'
import { Download, Plus } from 'lucide-react'
import salesService from '../services/salesService.js'
import goatService from '../services/goatService.js'
import useCrud from '../hooks/useCrud.js'
import EntityTable from '../components/tables/EntityTable.jsx'
import FormModal from '../components/modals/FormModal.jsx'
import FormSelectInput from '../components/forms/FormSelectInput.jsx'
import FormDateInput from '../components/forms/FormDateInput.jsx'
import FormTextInput from '../components/forms/FormTextInput.jsx'
import FormTextarea from '../components/forms/FormTextarea.jsx'
import { exportToPdf, exportToXlsx } from '../utils/exportUtils.js'

const salesSchema = Yup.object({
  goatId: Yup.number().nullable(),
  saleDate: Yup.date().required('Sale date is required'),
  buyerName: Yup.string().required('Buyer name is required'),
  salePrice: Yup.number().required('Sale price is required'),
})

const SalesPage = () => {
  const { items, loading, error, createItem, updateItem, deleteItem } = useCrud(salesService)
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
      render: (row) => row.goatTagId || 'Batch',
      exportAccessor: (row) => row.goatTagId || 'Batch',
    },
    {
      key: 'saleDate',
      label: 'Sale Date',
      render: (row) => new Date(row.saleDate).toLocaleDateString(),
      exportAccessor: (row) => new Date(row.saleDate).toLocaleDateString(),
    },
    { key: 'buyerName', label: 'Buyer' },
    { key: 'buyerContact', label: 'Contact' },
    {
      key: 'salePrice',
      label: 'Price (₹)',
      render: (row) => row.salePrice?.toLocaleString(),
      exportAccessor: (row) => row.salePrice,
    },
    { key: 'weightAtSaleKg', label: 'Weight (kg)' },
  ], [])

  const initialValues = editing || {
    goatId: '',
    saleDate: '',
    buyerName: '',
    buyerContact: '',
    salePrice: '',
    weightAtSaleKg: '',
    remarks: '',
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
      console.error('Failed to save sale', err)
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
        <h1 className="page-title">Sales & Customer Management</h1>
        <div className="d-flex gap-2">
          <Button variant="outline-secondary" onClick={() => exportToXlsx(mappedRows, 'sales-records')}>
            <Download size={16} className="me-2" /> Excel
          </Button>
          <Button variant="outline-secondary" onClick={() => exportToPdf(exportColumns, items, 'sales-records')}>
            <Download size={16} className="me-2" /> PDF
          </Button>
          <Button onClick={() => setShowModal(true)}>
            <Plus size={16} className="me-2" /> Record Sale
          </Button>
        </div>
      </div>

      <Card className="border-0 shadow-sm">
        <Card.Body>
          {error && <Alert variant="danger">Failed to load sales records</Alert>}
          <EntityTable
            columns={columns}
            data={items}
            onEdit={(item) => {
              setEditing({ ...item, goatId: item.goatId || '' })
              setShowModal(true)
            }}
            onDelete={(item) => deleteItem(item.id)}
          />
          {loading && <div className="text-muted small">Loading...</div>}
        </Card.Body>
      </Card>

      <FormModal
        title={editing ? 'Update Sale' : 'New Sale'}
        show={showModal}
        onHide={() => {
          setShowModal(false)
          setEditing(null)
        }}
        onSubmit={() => document.getElementById('sales-form-submit').click()}
        submitting={submitting}
      >
        <Formik initialValues={initialValues} validationSchema={salesSchema} enableReinitialize onSubmit={handleSubmit}>
          {({ handleSubmit: formSubmit }) => (
            <Form onSubmit={formSubmit}>
              <FormSelectInput name="goatId" label="Animal" options={[{ value: '', label: 'Batch Sale' }, ...goatOptions]} allowEmpty />
              <FormDateInput name="saleDate" label="Sale Date" />
              <FormTextInput name="buyerName" label="Buyer Name" />
              <FormTextInput name="buyerContact" label="Buyer Contact" />
              <FormTextInput name="salePrice" label="Sale Price (₹)" type="number" />
              <FormTextInput name="weightAtSaleKg" label="Weight at Sale (kg)" type="number" />
              <FormTextarea name="remarks" label="Remarks" rows={3} />
              <button type="submit" id="sales-form-submit" className="d-none" />
            </Form>
          )}
        </Formik>
      </FormModal>
    </div>
  )
}

export default SalesPage
