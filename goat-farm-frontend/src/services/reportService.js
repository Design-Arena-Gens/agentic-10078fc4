import apiClient from './apiClient.js'

export default {
  summary: async () => {
    const { data } = await apiClient.get('/api/reports/summary')
    return data
  },
  logs: async () => {
    const { data } = await apiClient.get('/api/reports/logs')
    return data
  },
  createLog: async (payload) => {
    const { data } = await apiClient.post('/api/reports/logs', payload)
    return data
  },
}
