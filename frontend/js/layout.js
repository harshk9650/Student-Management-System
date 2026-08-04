/* ============================================
   Renders the shared sidebar + topbar shell into
   any page that includes a <div id="app-shell"></div>
   ============================================ */

function renderShell(activePage, innerHtml) {
  const user = Auth.getUser() || {};
  const isAdmin = user.role === "ADMIN";

  const shell = document.getElementById("app-shell");
  shell.innerHTML = `
    <div class="app-shell">
      <nav class="sidebar">
        <span class="brand">🎓 SMS Portal</span>
        <ul class="nav flex-column">
          <li class="nav-item"><a class="nav-link ${activePage === 'dashboard' ? 'active' : ''}" href="dashboard.html">📊 Dashboard</a></li>
          <li class="nav-item"><a class="nav-link ${activePage === 'students' ? 'active' : ''}" href="students.html">🧑‍🎓 Students</a></li>
          ${isAdmin ? `<li class="nav-item"><a class="nav-link ${activePage === 'users' ? 'active' : ''}" href="users.html">👥 Manage Users</a></li>` : ""}
          <li class="nav-item"><a class="nav-link ${activePage === 'profile' ? 'active' : ''}" href="profile.html">🙍 Profile</a></li>
        </ul>
      </nav>
      <div class="main-content">
        <div class="topbar">
          <div>
            <h4 class="mb-0">${shellTitle(activePage)}</h4>
            <small class="text-muted">Signed in as ${escapeHtml(user.name || "")} (${escapeHtml(user.role || "")})</small>
          </div>
          <button class="btn btn-outline-danger btn-sm" onclick="Auth.logout()">Logout</button>
        </div>
        <div id="alert-container"></div>
        <div id="page-body"></div>
      </div>
    </div>
  `;
  document.getElementById("page-body").innerHTML = innerHtml || "";
}

function shellTitle(activePage) {
  switch (activePage) {
    case "dashboard": return "Dashboard";
    case "students": return "Students";
    case "users": return "Manage Users";
    case "profile": return "My Profile";
    default: return "";
  }
}
