import { useMemo, useState } from 'react'
import { Alert, Badge, Button, Card, Col, Row } from 'react-bootstrap'
import { Formik, Form } from 'formik'
import * as Yup from 'yup'
import { Download, Plus } from 'lucide-react'
import financeService from '../services/financeService.js'
import useCrud from '../hooks/useCrud.js'
import EntityTable from '../components/tables/EntityTable.jsx'
import FormModal from '../components/modals/FormModal.jsx'
import FormSelectInput from '../components/forms/FormSelectInput.jsx'
import FormDateInput from '../components/forms/FormDateInput.jsx'
import FormTextInput from '../components/forms/FormTextInput.jsx'
import FormTextarea from '../components/forms/FormTextarea.jsx'
import { exportToPdf, exportToXlsx } from '../utils/exportUtils.js'

const financeSchema = Yup.object({
  type: Yup.string().required('Type is required'),
  transactionDate: Yup.date().required('Date is required'),
  amount: Yup.number().required('Amount is required'),
})

const typeOptions = [
  { value: 'INCOME', label: 'Income' },
  { value: 'EXPENSE', label: 'Expense' },
]

const FinancePage = () => {
  const { items, loading, error, createItem, updateItem, deleteItem } = useCrud(financeService)
  const [showModal, setShowModal] = useState(false)
  const [editing, setEditing] = useState(null)
  const [submitting, setSubmitting] = useState(false)

  const incomeTotal = useMemo(() => items.filter((tx) => tx.type === 'INCOME').reduce((sum, tx) => sum + (tx.amount || 0), 0), [items])
  const expenseTotal = useMemo(() => items.filter((tx) => tx.type === 'EXPENSE').reduce((sum, tx) => sum + (tx.amount || 0), 0), [items])
  const netTotal = incomeTotal - expenseTotal

  const columns = useMemo(() => [
    {
      key: 'type',
      label: 'Type',
      render: (row) => <Badge bg={row.type === 'INCOME' ? 'success' : 'danger'}>{row.type}</Badge>,
      exportAccessor: (row) => row.type,
    },
    {
      key: 'transactionDate',
      label: 'Date',
      render: (row) => new Date(row.transactionDate).toLocaleDateString(),
      exportAccessor: (row) => new Date(row.transactionDate).toLocaleDateString(),
    },
    { key: 'category', label: 'Category' },
    {
      key: 'amount',
      label: 'Amount (₹)',
      render: (row) => row.amount?.toLocaleString(),
      exportAccessor: (row) => row.amount,
    },
    { key: 'counterparty', label: 'Counterparty' },
    { key: 'description', label: 'Description' },
  ], [])

  const initialValues = editing || {
    type: 'INCOME',
    transactionDate: '',
    amount: '',
    category: '',
    description: '',
    counterparty: '',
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
      console.error('Failed to save transaction', err)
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
        <h1 className="page-title">Finance & Cashflow</h1>
        <div className="d-flex gap-2">
          <Button variant="outline-secondary" onClick={() => exportToXlsx(mappedRows, 'financial-transactions')}>
            <Download size={16} className="me-2" /> Excel
          </Button>
          <Button variant="outline-secondary" onClick={() => exportToPdf(exportColumns, items, 'financial-transactions')}>
            <Download size={16} className="me-2" /> PDF
          </Button>
          <Button onClick={() => setShowModal(true)}>
            <Plus size={16} className="me-2" /> Add Transaction
          </Button>
        </div>
      </div>

      <Row className="g-3 mb-3">
        <Col md={4}>
          <Card className="border-0 shadow-sm bg-success text-white">
            <Card.Body>
              <div className="fw-semibold text-uppercase small opacity-75">Income</div>
              <h3 className="mb-0">₹{incomeTotal.toLocaleString()}</h3>
            </Card.Body>
          </Card>
        </Col>
        <Col md={4}>
          <Card className="border-0 shadow-sm bg-danger text-white">
            <Card.Body>
              <div className="fw-semibold text-uppercase small opacity-75">Expenses</div>
              <h3 className="mb-0">₹{expenseTotal.toLocaleString()}</h3>
            </Card.Body>
          </Card>
        </Col>
        <Col md={4}>
          <Card className={`border-0 shadow-sm ${netTotal >= 0 ? 'bg-primary' : 'bg-warning'} text-white`}>
            <Card.Body>
              <div className="fw-semibold text-uppercase small opacity-75">Net Position</div>
              <h3 className="mb-0">₹{netTotal.toLocaleString()}</h3>
            </Card.Body>
          </Card>
        </Col>
      </Row>

      <Card className="border-0 shadow-sm">
        <Card.Body>
          {error && <Alert variant="danger">Failed to load transactions</Alert>}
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
        title={editing ? 'Update Transaction' : 'New Transaction'}
        show={showModal}
        onHide={() => {
          setShowModal(false)
          setEditing(null)
        }}
        onSubmit={() => document.getElementById('finance-form-submit').click()}
        submitting={submitting}
      >
        <Formik initialValues={initialValues} validationSchema={financeSchema} enableReinitialize onSubmit={handleSubmit}>
          {({ handleSubmit: formSubmit }) => (
            <Form onSubmit={formSubmit}>
              <FormSelectInput name="type" label="Type" options={typeOptions} />
              <FormDateInput name="transactionDate" label="Date" />
              <FormTextInput name="amount" label="Amount (₹)" type="number" />
              <FormTextInput name="category" label="Category" />
              <FormTextInput name="counterparty" label="Counterparty" />
              <FormTextarea name="description" label="Description" rows={3} />
              <button type="submit" id="finance-form-submit" className="d-none" />
            </Form>
          )}
        </Formik>
      </FormModal>
    </div>
  )
}

export default FinancePage
