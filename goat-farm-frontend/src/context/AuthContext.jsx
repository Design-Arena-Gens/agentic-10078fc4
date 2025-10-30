import { createContext, useCallback, useContext, useEffect, useMemo, useState } from 'react'
import PropTypes from 'prop-types'
import authService from '../services/authService.js'
import { setAuthToken } from '../services/apiClient.js'

const AuthContext = createContext(null)

const STORAGE_KEY = 'goat-farm-auth'

export const AuthProvider = ({ children }) => {
  const [authState, setAuthState] = useState(() => {
    const stored = localStorage.getItem(STORAGE_KEY)
    if (stored) {
      try {
        const parsed = JSON.parse(stored)
        setAuthToken(parsed?.token)
        return parsed
      } catch (err) {
        console.warn('Failed to parse auth state', err)
      }
    }
    return { token: null, user: null }
  })

  useEffect(() => {
    if (authState?.token) {
      setAuthToken(authState.token)
    }
  }, [authState?.token])

  const login = useCallback(async (credentials) => {
    const response = await authService.login(credentials)
    const payload = {
      token: response.token,
      user: {
        username: response.username,
        roles: Array.isArray(response.roles) ? response.roles : [],
        issuedAt: response.issuedAt,
        expiresAt: response.expiresAt,
      },
    }
    localStorage.setItem(STORAGE_KEY, JSON.stringify(payload))
    setAuthToken(payload.token)
    setAuthState(payload)
    return payload
  }, [])

  const logout = useCallback(() => {
    localStorage.removeItem(STORAGE_KEY)
    setAuthToken(null)
    setAuthState({ token: null, user: null })
  }, [])

  const value = useMemo(() => ({
    token: authState?.token,
    user: authState?.user,
    isAuthenticated: Boolean(authState?.token),
    login,
    logout,
  }), [authState, login, logout])

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

AuthProvider.propTypes = {
  children: PropTypes.node.isRequired,
}

// eslint-disable-next-line react-refresh/only-export-components
export const useAuth = () => {
  const context = useContext(AuthContext)
  if (!context) {
    throw new Error('useAuth must be used within AuthProvider')
  }
  return context
}

export default AuthContext
