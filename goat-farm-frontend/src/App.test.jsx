import { describe, it, expect, vi } from 'vitest'
import { render, screen } from '@testing-library/react'
import { MemoryRouter } from 'react-router-dom'
import App from './App.jsx'
import { AuthProvider } from './context/AuthContext.jsx'

vi.mock('./services/authService.js', () => ({
  __esModule: true,
  default: {
    login: vi.fn(),
    register: vi.fn(),
  },
}))

vi.mock('./services/apiClient.js', () => ({
  __esModule: true,
  default: {
    defaults: { headers: { common: {} } },
  },
  setAuthToken: vi.fn(),
}))

describe('App routing', () => {
  it('renders login screen for unauthenticated users', () => {
    render(
      <MemoryRouter>
        <AuthProvider>
          <App />
        </AuthProvider>
      </MemoryRouter>,
    )

    expect(screen.getByText(/Sign in to manage farm operations/i)).toBeInTheDocument()
  })
})
