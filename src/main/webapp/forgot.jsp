<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Forgot password - Student Management</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=IBM+Plex+Sans:wght@400;500;600&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="style.css">
</head>
<body data-page="forgot" method="post">

  <header class="topbar"><span class="brand">Student Management</span></header>

  <main class="page">
    <div class="card">
      <h1>Forgot password</h1>
      <p class="hint">Enter the email and phone number you signed up with.</p>

      <form id="forgot-form" novalidate>
        <label for="email">Email</label>
        <input id="email" name="email" type="email" required>

        <label for="phone">Phone number</label>
        <input id="phone" name="phone" type="tel" inputmode="numeric" required>

        <div class="button-row">
          <button type="submit" class="btn">Find my password</button>
          <a href="index.jsp" class="btn btn-outline">Back to log in</a>
        </div>

        <p id="msg" class="msg" role="alert"></p>
      </form>
    </div>
  </main>

  <script src="app.js"></script>
</body>
</html>
