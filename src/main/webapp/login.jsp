<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>Login - HMS</title>
  <link rel="icon" type="image/png" sizes="32x32" href="assets/logo.png">
  <link rel="shortcut icon" href="assets/logo.png" type="image/png">
  
  <link href="//maxcdn.bootstrapcdn.com/bootstrap/4.1.1/css/bootstrap.min.css" rel="stylesheet">

  <style>
    body {
      margin: 0;
      padding: 0;
      font-family: Arial, sans-serif;
      height: 100vh;
      display: flex;
      justify-content: center;
      align-items: center;
      background: url('assets/hospital-bg.jpg') no-repeat center center fixed;
      background-size: cover;
    }
    .login-box {
      background: rgba(255, 255, 255, 0.95);
      padding: 30px;
      border-radius: 12px;
      box-shadow: 0px 4px 20px rgba(0,0,0,0.2);
      width: 350px;
      text-align: center;
    }
    .login-box h3 {
      margin-bottom: 20px;
      color: #333;
    }
    .login-box .form-control {
      margin-bottom: 15px;
      border-radius: 8px;
    }
    .login-box button {
      width: 100%;
      border-radius: 8px;
      padding: 10px;
      font-size: 16px;
    }
    .login-box a {
      display: block;
      margin-top: 10px;
      color: #007bff !important; /* Fix visibility */
      font-weight: bold;
    }
    .login-box a:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>
  <div class="login-box">
    <h3>Login</h3>
    <form method="post" action="LoginServlet">
      <input type="email" class="form-control" name="email" placeholder="Email" required>
      <input type="password" class="form-control" name="password" placeholder="Password" required>
      <button type="submit" class="btn btn-primary">Login</button>
      <a href="register.jsp">Register</a>
    </form>

    <div style="margin-top:10px;">
      <% if(request.getParameter("error") != null){ %>
        <span style="color:red;"><%= java.net.URLDecoder.decode(request.getParameter("error"), "UTF-8") %></span>
      <% } else if(request.getParameter("msg") != null){ %>
        <span style="color:green;"><%= request.getParameter("msg") %></span>
      <% } %>
    </div>
  </div>
</body>
</html>
