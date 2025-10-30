import apiClient from './apiClient.js'

const resource = '/api/finance'

export default {
  list: async () => {
    const { data } = await apiClient.get(resource)
    return data
  },
  get: async (id) => {
    const { data } = await apiClient.get(`${resource}/${id}`)
    return data
  },
  create: async (payload) => {
    const { data } = await apiClient.post(resource, payload)
    return data
  },
  update: async (id, payload) => {
    const { data } = await apiClient.put(`${resource}/${id}`, payload)
    return data
  },
  remove: async (id) => {
    await apiClient.delete(`${resource}/${id}`)
  },
}
