import { useMemo, useState } from 'react'
import { Alert, Button, Card } from 'react-bootstrap'
import { Formik, Form } from 'formik'
import * as Yup from 'yup'
import { Download, Plus } from 'lucide-react'
import inventoryService from '../services/inventoryService.js'
import useCrud from '../hooks/useCrud.js'
import EntityTable from '../components/tables/EntityTable.jsx'
import FormModal from '../components/modals/FormModal.jsx'
import FormTextInput from '../components/forms/FormTextInput.jsx'
import FormDateInput from '../components/forms/FormDateInput.jsx'
import FormTextarea from '../components/forms/FormTextarea.jsx'
import { exportToPdf, exportToXlsx } from '../utils/exportUtils.js'

const inventorySchema = Yup.object({
  itemName: Yup.string().required('Item name is required'),
  quantity: Yup.number().required('Quantity is required'),
  unit: Yup.string().nullable(),
})

const InventoryPage = () => {
  const { items, loading, error, createItem, updateItem, deleteItem } = useCrud(inventoryService)
  const [showModal, setShowModal] = useState(false)
  const [editing, setEditing] = useState(null)
  const [submitting, setSubmitting] = useState(false)

  const columns = useMemo(() => [
    { key: 'itemName', label: 'Item' },
    { key: 'category', label: 'Category' },
    { key: 'quantity', label: 'Quantity' },
    { key: 'unit', label: 'Unit' },
    { key: 'reorderLevel', label: 'Reorder Level' },
    { key: 'supplier', label: 'Supplier' },
    {
      key: 'lastPurchaseDate',
      label: 'Last Purchase',
      render: (row) => (row.lastPurchaseDate ? new Date(row.lastPurchaseDate).toLocaleDateString() : '—'),
      exportAccessor: (row) => (row.lastPurchaseDate ? new Date(row.lastPurchaseDate).toLocaleDateString() : ''),
    },
    { key: 'costPerUnit', label: 'Cost/Unit (₹)' },
  ], [])

  const initialValues = editing || {
    itemName: '',
    category: '',
    quantity: '',
    unit: '',
    reorderLevel: '',
    supplier: '',
    lastPurchaseDate: '',
    costPerUnit: '',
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
      console.error('Failed to save inventory item', err)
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
        <h1 className="page-title">Inventory & Assets</h1>
        <div className="d-flex gap-2">
          <Button variant="outline-secondary" onClick={() => exportToXlsx(mappedRows, 'inventory-items')}>
            <Download size={16} className="me-2" /> Excel
          </Button>
          <Button variant="outline-secondary" onClick={() => exportToPdf(exportColumns, items, 'inventory-items')}>
            <Download size={16} className="me-2" /> PDF
          </Button>
          <Button onClick={() => setShowModal(true)}>
            <Plus size={16} className="me-2" /> Add Item
          </Button>
        </div>
      </div>

      <Card className="border-0 shadow-sm">
        <Card.Body>
          {error && <Alert variant="danger">Failed to load inventory items</Alert>}
          <EntityTable
            columns={columns}
            data={items}
            onEdit={(item) => {
              setEditing({ ...item, lastPurchaseDate: item.lastPurchaseDate || '' })
              setShowModal(true)
            }}
            onDelete={(item) => deleteItem(item.id)}
          />
          {loading && <div className="text-muted small">Loading...</div>}
        </Card.Body>
      </Card>

      <FormModal
        title={editing ? 'Update Inventory Item' : 'New Inventory Item'}
        show={showModal}
        onHide={() => {
          setShowModal(false)
          setEditing(null)
        }}
        onSubmit={() => document.getElementById('inventory-form-submit').click()}
        submitting={submitting}
      >
        <Formik initialValues={initialValues} validationSchema={inventorySchema} enableReinitialize onSubmit={handleSubmit}>
          {({ handleSubmit: formSubmit }) => (
            <Form onSubmit={formSubmit}>
              <FormTextInput name="itemName" label="Item Name" />
              <FormTextInput name="category" label="Category" />
              <FormTextInput name="quantity" label="Quantity" type="number" />
              <FormTextInput name="unit" label="Unit" />
              <FormTextInput name="reorderLevel" label="Reorder Level" type="number" />
              <FormTextInput name="supplier" label="Supplier" />
              <FormDateInput name="lastPurchaseDate" label="Last Purchase Date" />
              <FormTextInput name="costPerUnit" label="Cost per Unit (₹)" type="number" />
              <FormTextarea name="notes" label="Notes" rows={3} />
              <button type="submit" id="inventory-form-submit" className="d-none" />
            </Form>
          )}
        </Formik>
      </FormModal>
    </div>
  )
}

export default InventoryPage
