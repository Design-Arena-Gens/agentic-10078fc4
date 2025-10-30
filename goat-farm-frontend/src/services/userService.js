import apiClient from './apiClient.js'

const resource = '/api/users'

export default {
  list: async () => {
    const { data } = await apiClient.get(resource)
    return data
  },
  updateStatus: async (id, active) => {
    const { data } = await apiClient.patch(`${resource}/${id}/status`, { active })
    return data
  },
  updateRoles: async (id, roles) => {
    const { data } = await apiClient.patch(`${resource}/${id}/roles`, { roles })
    return data
  },
}
