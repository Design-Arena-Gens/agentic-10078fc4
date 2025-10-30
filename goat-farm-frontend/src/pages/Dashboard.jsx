import { useEffect, useState } from 'react'
import { Row, Col, Card } from 'react-bootstrap'
import { Activity, Beef, ClipboardList, CreditCard } from 'lucide-react'
import { ResponsiveContainer, BarChart, Bar, XAxis, YAxis, Tooltip, LineChart, Line, CartesianGrid } from 'recharts'
import reportService from '../services/reportService.js'
import StatCard from '../components/global/StatCard.jsx'
import LoadingSpinner from '../components/global/LoadingSpinner.jsx'

const DashboardPage = () => {
  const [summary, setSummary] = useState(null)
  const [loading, setLoading] = useState(false)

  useEffect(() => {
    const fetchSummary = async () => {
      setLoading(true)
      try {
        const data = await reportService.summary()
        setSummary(data)
      } catch (error) {
        console.error('Failed to load dashboard summary', error)
      } finally {
        setLoading(false)
      }
    }
    fetchSummary()
  }, [])

  if (loading || !summary) {
    return <LoadingSpinner message="Loading dashboard metrics" />
  }

  const herdData = [
    { name: 'Does', value: summary.does },
    { name: 'Bucks', value: summary.bucks },
    { name: 'Kids', value: summary.kids },
    { name: 'Pregnant', value: summary.pregnantDoes },
  ]

  const financeTrend = [
    { name: 'Income', amount: summary.totalIncome },
    { name: 'Expense', amount: summary.totalExpense },
    { name: 'Net', amount: summary.netIncome },
  ]

  return (
    <div>
      <div className="page-header">
        <h1 className="page-title">Farm Operations Dashboard</h1>
      </div>
      <Row className="g-4">
        <Col md={6} xl={3}>
          <StatCard title="Total Herd" value={summary.totalGoats} subtitle="All goats on farm" icon={Beef} variant="primary" />
        </Col>
        <Col md={6} xl={3}>
          <StatCard title="Pregnant Does" value={summary.pregnantDoes} subtitle="Breeding program" icon={ClipboardList} variant="success" />
        </Col>
        <Col md={6} xl={3}>
          <StatCard title="Upcoming Feedings" value={summary.upcomingFeedSchedules} subtitle="Next 7 days" icon={Activity} variant="info" />
        </Col>
        <Col md={6} xl={3}>
          <StatCard title="Net Income" value={`₹${summary.netIncome.toLocaleString(undefined, { maximumFractionDigits: 0 })}`} subtitle="To date" icon={CreditCard} variant="warning" />
        </Col>
      </Row>

      <Row className="g-4 mt-2">
        <Col lg={6}>
          <Card className="shadow-sm border-0">
            <Card.Header className="bg-white fw-semibold">Herd Composition</Card.Header>
            <Card.Body style={{ height: 320 }}>
              <ResponsiveContainer width="100%" height="100%">
                <BarChart data={herdData}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="name" />
                  <YAxis allowDecimals={false} />
                  <Tooltip />
                  <Bar dataKey="value" fill="#4f46e5" radius={[6, 6, 0, 0]} />
                </BarChart>
              </ResponsiveContainer>
            </Card.Body>
          </Card>
        </Col>
        <Col lg={6}>
          <Card className="shadow-sm border-0">
            <Card.Header className="bg-white fw-semibold">Financial Snapshot</Card.Header>
            <Card.Body style={{ height: 320 }}>
              <ResponsiveContainer width="100%" height="100%">
                <LineChart data={financeTrend}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="name" />
                  <YAxis />
                  <Tooltip />
                  <Line type="monotone" dataKey="amount" stroke="#16a34a" strokeWidth={3} dot />
                </LineChart>
              </ResponsiveContainer>
            </Card.Body>
          </Card>
        </Col>
      </Row>

      <Row className="g-4 mt-2">
        <Col xl={6}>
          <Card className="shadow-sm border-0">
            <Card.Header className="bg-white fw-semibold">Key Operational Alerts</Card.Header>
            <Card.Body>
              <ul className="list-unstyled mb-0">
                <li className="mb-3">
                  <strong>{summary.upcomingFeedSchedules}</strong> feed schedules due in the next 7 days. Ensure feed inventory is adequate.
                </li>
                <li className="mb-3">
                  <strong>{summary.recentHealthEvents}</strong> health events recorded in the last 30 days. Review follow-up for critical cases.
                </li>
                <li>
                  Net income stands at <strong>₹{summary.netIncome.toLocaleString(undefined, { maximumFractionDigits: 0 })}</strong>. Track expenses to maintain profitability.
                </li>
              </ul>
            </Card.Body>
          </Card>
        </Col>
        <Col xl={6}>
          <Card className="shadow-sm border-0">
            <Card.Header className="bg-white fw-semibold">Best Practices Checklist</Card.Header>
            <Card.Body>
              <ul className="mb-0">
                <li>Ensure daily health observations for newborn kids.</li>
                <li>Review breeding calendar to align upcoming services.</li>
                <li>Audit feed conversion ratios monthly for optimization.</li>
                <li>Back up financial and herd records weekly.</li>
              </ul>
            </Card.Body>
          </Card>
        </Col>
      </Row>
    </div>
  )
}

export default DashboardPage
