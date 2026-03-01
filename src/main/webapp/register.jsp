<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Register - Global Care Hospitals</title>
  <link rel="icon" type="image/png" sizes="32x32" href="assets/logo.png">
<link rel="shortcut icon" href="assets/logo.png" type="image/png">
  

  <!-- Bootstrap -->
  <link href="//maxcdn.bootstrapcdn.com/bootstrap/4.1.1/css/bootstrap.min.css" rel="stylesheet">

  <!-- Font Awesome for icons -->
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

  <!-- Custom CSS -->
  <link rel="stylesheet" href="style1.css">
  <style>
    body {
      font-family: 'Poppins', sans-serif;
      background: url('assets/resgister1-bg.jpg') no-repeat center center fixed;
      background-size: cover;
      min-height: 100vh;
      margin: 0;
      padding: 0;
    }

    .register-wrapper {
      min-height: 100vh;
      display: flex;
      justify-content: center;
      align-items: center;
      padding: 20px;
      backdrop-filter: blur(3px); /* optional: soft blur effect */
    }

    .register-card {
      background: rgba(255, 255, 255, 0.92); /* transparent white */
      border-radius: 15px;
      overflow: hidden;
      max-width: 950px;
      width: 100%;
      box-shadow: 0 8px 25px rgba(0, 0, 0, 0.25);
      display: flex;
      flex-wrap: wrap;
    }

    .register-left {
      background: linear-gradient(135deg, #0072ff, #00c6ff);
      color: #fff;
      padding: 40px 20px;
      text-align: center;
    }

    .register-left h2 {
      font-weight: 700;
      margin-bottom: 15px;
    }

    .register-left img {
      max-width: 220px;
      margin-top: 15px;
    }

    .register-right {
      padding: 40px 30px;
    }

    .register-right h3 {
      color: #003366;
      font-weight: 600;
      margin-bottom: 20px;
    }

    .form-control {
      border-radius: 8px;
      border: 1px solid #ccc;
    }

    .form-control:focus {
      border-color: #0072ff;
      box-shadow: 0 0 6px rgba(0, 114, 255, 0.3);
    }

    .btn-primary {
      background: #0072ff;
      border: none;
      border-radius: 8px;
      padding: 10px;
      font-weight: bold;
    }

    .btn-primary:hover {
      background: #0056b3;
    }
  </style>
</head>
<body>


  <div class="register-wrapper d-flex justify-content-center align-items-center">
    <div class="register-card row">
      
      <!-- Left Side (branding) -->
      <div class="col-md-5 register-left d-flex flex-column justify-content-center align-items-center">
        <h2><i class="fa-solid fa-hospital"></i> <br>Global Care Hospitals</h2>
        <p>Providing best quality healthcare services for you and your family.</p>
        <img src="assets/doctor.png" alt="Doctor" class="img-fluid">
      </div>

      <!-- Right Side (form) -->
      <div class="col-md-7 register-right">
        <h3 class="mb-4 text-center">Create an Account</h3>
        <form method="post" action="RegisterServlet" onsubmit="return checkLength();">
          <div class="form-row">
            <div class="form-group col-md-6">
              <input id="fname" type="text" class="form-control" name="fname" placeholder="First Name *" required onkeydown="return alphaOnly(event);">
            </div>
            <div class="form-group col-md-6">
              <input id="lname" type="text" class="form-control" name="lname" placeholder="Last Name *" required onkeydown="return alphaOnly(event);">
            </div>
          </div>

          <div class="form-row">
            <div class="form-group col-md-6">
              <input id="email" type="email" class="form-control" name="email" placeholder="Your Email *" required>
            </div>
            <div class="form-group col-md-6">
              <input id="contact" type="tel" class="form-control" name="contact" placeholder="Phone">
            </div>
          </div>

          <div class="form-row">
            <div class="form-group col-md-6">
              <input id="password" type="password" class="form-control" name="password" placeholder="Password *" required onkeyup="checkPasswordMatch();">
            </div>
            <div class="form-group col-md-6">
              <input id="cpassword" type="password" class="form-control" name="cpassword" placeholder="Confirm Password *" required onkeyup="checkPasswordMatch();">
              <span id="message"></span>
            </div>
          </div>

          <div class="form-row">
            <div class="form-group col-md-6">
              <select class="form-control" name="role">
                <option value="PATIENT" selected>Patient</option>
                <option value="DOCTOR">Doctor</option>
                <option value="ADMIN">Admin</option>
              </select>
            </div>
            <div class="form-group col-md-6">
              <input type="text" class="form-control" name="spec" placeholder="Specialization (for doctor)">
            </div>
          </div>

          <button type="submit" class="btn btn-primary btn-block"><i class="fa-solid fa-user-plus"></i> Register</button>
          <a href="login.jsp" class="btn btn-link btn-block">Already have an account? Login</a>

          <div class="mt-3">
            <% if(request.getParameter("error") != null){ %>
              <span style="color:red;"><%= java.net.URLDecoder.decode(request.getParameter("error"), "UTF-8") %></span>
            <% } else if(request.getParameter("msg") != null){ %>
              <span style="color:limegreen;"><%= request.getParameter("msg") %></span>
            <% } %>
          </div>
        </form>
      </div>
    </div>
  </div>

  <script src="js/form.js"></script>
</body>
</html>
