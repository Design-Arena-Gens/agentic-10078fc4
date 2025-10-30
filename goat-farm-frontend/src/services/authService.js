import apiClient from './apiClient.js'

const authService = {
  login: async (credentials) => {
    const { data } = await apiClient.post('/api/auth/login', credentials)
    return data
  },
  register: async (payload) => {
    const { data } = await apiClient.post('/api/auth/register', payload)
    return data
  },
}

export default authService
