<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Admin - Student Management</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=IBM+Plex+Sans:wght@400;500;600&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="style.css">
</head>
<body data-page="admin" method="post">

  <header class="topbar">
    <span class="brand">Student Management</span>
    <nav>
      <a href="profile.jsp">My profile</a>
      <button type="button" class="linklike" id="logout">Log out</button>
    </nav>
  </header>

  <main class="page">
    <div class="card admin">
      <h1 id="welcome">Admin <span class="badge">sid 1</span></h1>
      <p class="hint" id="count"></p>

      <p id="msg" class="msg" role="alert"></p>

      <div class="table-wrap">
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Phone</th>
              <th>Email</th>
              <th>Branch</th>
              <th>Location</th>
              <th></th>
            </tr>
          </thead>
          <tbody id="rows"></tbody>
        </table>
      </div>
      <p class="empty" id="empty" hidden>No students have signed up yet.</p>
    </div>
  </main>

  <script src="app.js"></script>
</body>
</html>
    