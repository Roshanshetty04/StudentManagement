<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Sign up - Student Management</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=IBM+Plex+Sans:wght@400;500;600&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="style.css">
</head>
<body data-page="signup" method="post">

  <header class="topbar"><span class="brand">Student Management</span></header>

  <main class="page">
    <div class="card wide">
      <h1>Sign up</h1>

      <form id="signup-form" novalidate method="post">
        <div class="row">
          <div>
            <label for="sname">Name</label>
            <input id="sname" name="sname" type="text" required>
          </div>
          <div>
            <label for="phone">Phone number</label>
            <input id="phone" name="phone" type="tel" inputmode="numeric" required>
          </div>
        </div>

        <label for="email">Email</label>
        <input id="email" name="email" type="email" required>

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

        <div class="row">
          <div>
            <label for="password">Password</label>
            <input id="password" name="password" type="password" autocomplete="new-password" required>
          </div>
          <div>
            <label for="confirm">Confirm password</label>
            <input id="confirm" name="confirm" type="password" autocomplete="new-password" required>
          </div>
        </div>

        <div class="button-row">
          <button type="submit" class="btn">Sign up</button>
          <a href="index.jsp" class="btn btn-outline">Back to log in</a>
        </div>

        <p id="msg" class="msg" role="alert"></p>
      </form>
    </div>
  </main>

  <script src="app.js"></script>
</body>
</html>
