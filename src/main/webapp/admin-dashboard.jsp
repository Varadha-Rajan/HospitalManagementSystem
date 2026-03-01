<%@page import="model.User" %>
<%@page session="true" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"ADMIN".equals(user.getRole())) {
        response.sendRedirect("login.jsp?error=Admin+login+required");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8"/>
  <title>Admin Dashboard</title>
  <link rel="stylesheet" href="style1.css">
</head>
<body>
  <div class="container" style="margin-top:80px;">
    <h3>Admin Panel — Welcome <%= user.getFname() %></h3>
    <a href="LogoutServlet" class="btn btn-secondary">Logout</a>
  </div>
</body>
</html>
