<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>My profile - Student Management</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=IBM+Plex+Sans:wght@400;500;600&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="style.css">
</head>
<body data-page="profile" method="get">

  <header class="topbar">
    <span class="brand">Student Management</span>
    <nav>
      <a id="admin-link" href="admin.jsp" hidden>Admin page</a>
      <button type="button" class="linklike" id="logout">Log out</button>
    </nav>
  </header>

  <main class="page">
    <div class="card wide">
      <h1 id="welcome">My profile</h1>

      <article class="id-card">
        <header>
          <span>Student ID</span>
          <span class="id-number" id="v-sid"></span>
        </header>
        <p class="id-name" id="v-sname"></p>
        <dl>
          <div><dt>Phone</dt><dd id="v-phone"></dd></div>
          <div><dt>Email</dt><dd id="v-email"></dd></div>
          <div><dt>Branch</dt><dd id="v-branch"></dd></div>
          <div><dt>Location</dt><dd id="v-location"></dd></div>
        </dl>
      </article>

      <h2 class="sub">Update details</h2>
      <form id="update-form" novalidate method="post">
        <label for="sname">Name</label>
        <input id="sname" name="sname" type="text" required>

        <div class="row">
          <div>
            <label for="branch">Branch</label>
            <input id="branch" name="branch" type="text" required>
          </div>
          <div>
            <label for="location">Location</label>
            <input id="location" name="location" type="text" required>
          </div>
        </div>

        <div class="button-row">
          <button type="submit" class="btn">Save changes</button>
        </div>
        <p id="msg" class="msg" role="alert"></p>
      </form>

      <h2 class="sub">Delete account</h2>
      <p class="hint">This record will be permanently deleted from the database.</p>
      <div class="button-row" id="delete-start">
        <button type="button" class="btn btn-danger" id="delete-btn">Delete my account</button>
      </div>
      <div class="msg error show" id="delete-confirm" hidden>
        Are you sure? This cannot be undone.
        <div class="button-row">
          <button type="button" class="btn btn-danger btn-small" id="delete-yes">Yes, delete</button>
          <button type="button" class="btn btn-outline btn-small" id="delete-no">No, keep it</button>
        </div>
      </div>
    </div>
  </main>

  <script src="app.js"></script>
</body>
</html>
