/* ============================================
   Central API helper.
   Wraps fetch(): attaches the JWT, handles JSON parsing,
   and redirects to login on 401 / unauthorized access on 403.
   ============================================ */

const API_BASE_URL = "http://localhost:8080/api";

const Auth = {
  getToken() {
    return localStorage.getItem("sms_token");
  },
  getUser() {
    const raw = localStorage.getItem("sms_user");
    return raw ? JSON.parse(raw) : null;
  },
  setSession(token, user) {
    localStorage.setItem("sms_token", token);
    localStorage.setItem("sms_user", JSON.stringify(user));
  },
  clearSession() {
    localStorage.removeItem("sms_token");
    localStorage.removeItem("sms_user");
  },
  isLoggedIn() {
    return !!this.getToken();
  },
  isAdmin() {
    const user = this.getUser();
    return !!user && user.role === "ADMIN";
  },
  requireAuth() {
    if (!this.isLoggedIn()) {
      window.location.href = "login.html";
    }
  },
  requireAdmin() {
    this.requireAuth();
    if (!this.isAdmin()) {
      window.location.href = "403.html";
    }
  },
  logout() {
    // Best-effort call; JWTs are stateless so there's nothing to invalidate server-side.
    apiFetch("/auth/logout", { method: "POST" }).finally(() => {
      this.clearSession();
      window.location.href = "login.html";
    });
  },
};

/**
 * Wrapper around fetch() that:
 *  - Prefixes API_BASE_URL
 *  - Adds Content-Type + Authorization headers automatically
 *  - Parses JSON and unwraps the { success, message, data } envelope
 *  - Redirects to login.html on 401 and 403.html on 403
 */
async function apiFetch(path, options = {}) {
  const headers = Object.assign(
    { "Content-Type": "application/json" },
    options.headers || {}
  );

  const token = Auth.getToken();
  if (token) {
    headers["Authorization"] = `Bearer ${token}`;
  }

  let response;
  try {
    response = await fetch(`${API_BASE_URL}${path}`, { ...options, headers });
  } catch (networkErr) {
    throw new Error("Could not reach the server. Is the backend running on http://localhost:8080 ?");
  }

  if (response.status === 401) {
    Auth.clearSession();
    window.location.href = "login.html";
    throw new Error("Session expired. Please log in again.");
  }

  if (response.status === 403) {
    window.location.href = "403.html";
    throw new Error("You do not have permission to do that.");
  }

  if (response.status === 404 && path !== "" ) {
    // Let callers handle 404s from the API themselves (e.g. "record not found")
    // rather than redirecting the whole page - only navigation triggers page 404.
  }

  let body = null;
  const text = await response.text();
  if (text) {
    try {
      body = JSON.parse(text);
    } catch (e) {
      body = null;
    }
  }

  if (!response.ok) {
    const message = (body && body.message) ? body.message : `Request failed with status ${response.status}`;
    throw new Error(message);
  }

  return body ? body.data : null;
}

function showAlert(containerId, message, type = "danger") {
  const container = document.getElementById(containerId);
  if (!container) return;
  container.innerHTML = `<div class="alert alert-${type} alert-dismissible fade show" role="alert">
      ${message}
      <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>`;
}

function escapeHtml(str) {
  if (str === null || str === undefined) return "";
  return String(str)
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;");
}
