<%@page import="model.User" %>
<%@page session="true" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"DOCTOR".equals(user.getRole())) {
        response.sendRedirect("login.jsp?error=Doctor+login+required");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8"/>
  <title>Doctor Dashboard</title>
  <link rel="stylesheet" href="style1.css">
  <link href="//maxcdn.bootstrapcdn.com/bootstrap/4.1.1/css/bootstrap.min.css" rel="stylesheet">
  
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark fixed-top">
  <div class="container">
    <a class="navbar-brand" href="#">
      <h4><i class="fa fa-user-md"></i> Global Hospitals</h4>
    </a>
    <ul class="navbar-nav ml-auto">
      <li class="nav-item"><a class="nav-link" href="LogoutServlet">Logout</a></li>
    </ul>
  </div>
</nav>

<div class="container" style="margin-top:100px;">
  <h3>Welcome Dr. <%= user.getFname() %> <%= user.getLname() %></h3>
  <p>Email: <%= user.getEmail() %></p>
  <p>Specialization: <%= user.getSpec() %></p>

  <div class="row">
    <!-- View Appointments -->
    <div class="col-md-4">
      <div class="card p-3">
        <h5>Appointments</h5>
        <a href="DoctorAppointmentsServlet" class="btn btn-primary">View Appointments</a>
      </div>
    </div>
    
    <div class="col-md-4">
  <div class="card p-3">
    <h5>Billing</h5>
    <a href="bill-generate.jsp" class="btn btn-success">Generate Bill</a>
  </div>
</div>
    

    <!-- View / Write Prescriptions -->
    <div class="col-md-4">
      <div class="card p-3">
        <h5>Prescriptions</h5>
        <a href="DoctorPrescriptionsServlet" class="btn btn-primary">View / Write Prescriptions</a>
      </div>
    </div>
  </div>
</div>
</body>
</html>
