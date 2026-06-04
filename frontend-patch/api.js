
const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api';

function getToken() {
  try {
    const user = JSON.parse(localStorage.getItem('enterpriseUser') || '{}');
    return user?.token || null;
  } catch {
    return null;
  }
}

async function request(path, options = {}) {
  const token = getToken();
  const headers = {
    'Content-Type': 'application/json',
    ...(token ? { Authorization: `Bearer ${token}` } : {}),
    ...(options.headers || {}),
  };

  const response = await fetch(`${API_BASE_URL}${path}`, { ...options, headers });

  if (!response.ok) {
    let message = 'Unexpected API error';
    try {
      const error = await response.json();
      message = error.message || message;
    } catch (_) {}
    throw new Error(message);
  }
  if (response.status === 204) return null;
  return response.json();
}

export const api = {
  baseUrl: API_BASE_URL,

  // ── Dashboard ──────────────────────────────────────────────────────────────
  getSummary: () => request('/dashboard/summary'),

  // ── Users ─────────────────────────────────────────────────────────────────
  getUsers:     () => request('/users'),
  registerUser: (payload) => request('/users/register', { method: 'POST', body: JSON.stringify(payload) }),
  login:        (documentNumber) => request('/users/login', { method: 'POST', body: JSON.stringify({ documentNumber }) }),

  // ── Employees ─────────────────────────────────────────────────────────────
  getEmployees:   () => request('/employees'),
  createEmployee: (payload) => request('/employees', { method: 'POST', body: JSON.stringify(payload) }),
  updateEmployee: (id, payload) => request(`/employees/${id}`, { method: 'PUT', body: JSON.stringify(payload) }),
  deleteEmployee: (id) => request(`/employees/${id}`, { method: 'DELETE' }),

  // ── Contracts ─────────────────────────────────────────────────────────────
  getContracts:   () => request('/contracts'),
  createContract: (payload) => request('/contracts', { method: 'POST', body: JSON.stringify(payload) }),
  updateContract: (id, payload) => request(`/contracts/${id}`, { method: 'PUT', body: JSON.stringify(payload) }),
  deleteContract: (id) => request(`/contracts/${id}`, { method: 'DELETE' }),

  // ── Applications ──────────────────────────────────────────────────────────
  getApplications:   () => request('/applications'),
  createApplication: (payload) => request('/applications', { method: 'POST', body: JSON.stringify(payload) }),

  // ── Hirings ───────────────────────────────────────────────────────────────
  getHirings:   () => request('/hirings'),
  createHiring: (payload) => request('/hirings', { method: 'POST', body: JSON.stringify(payload) }),

  // ── Analytics — CSV downloads (public, no token needed) ───────────────────
  csvUrl: (name) => `${API_BASE_URL}/analytics/${name}.csv`,

  // ── CSV import helpers (multipart/form-data) ──────────────────────────────
  importEmployeesCsv: (file) => {
    const token = getToken();
    const formData = new FormData();
    formData.append('file', file);
    return fetch(`${API_BASE_URL}/employees/import`, {
      method: 'POST',
      headers: token ? { Authorization: `Bearer ${token}` } : {},
      body: formData,
    }).then((r) => r.json());
  },

  importApplicationsCsv: (file) => {
    const token = getToken();
    const formData = new FormData();
    formData.append('file', file);
    return fetch(`${API_BASE_URL}/analytics/import/applications`, {
      method: 'POST',
      headers: token ? { Authorization: `Bearer ${token}` } : {},
      body: formData,
    }).then((r) => r.json());
  },
};
