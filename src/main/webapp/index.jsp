<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Log in - Student Management</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=IBM+Plex+Sans:wght@400;500;600&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="style.css">
</head>
<body data-page="login" method="post">

  <header class="topbar"><span class="brand">Student Management</span></header>

  <main class="page">
    <div class="card">
      <h1>Log in</h1>

      <form id="login-form" novalidate method="post">
        <label for="phone">Phone number</label>
        <input id="phone" name="phone" type="tel" inputmode="numeric" autocomplete="username" required>

        <label for="password">Password</label>
        <input id="password" name="password" type="password" autocomplete="current-password" required>

        <div class="button-row">
          <button type="submit" class="btn">Log in</button>
          <a href="signup.jsp" class="btn btn-outline">Sign up</a>
        </div>

        <p id="msg" class="msg error" role="alert"></p>
      </form>

      <p class="below"><a href="forgot.jsp">Forgot password?</a></p>
    </div>
  </main>

  <script src="app.js"></script>
</body>
</html>
