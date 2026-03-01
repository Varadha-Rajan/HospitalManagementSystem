<%@ page import="java.util.List" %>
<%@ page import="java.util.*" %>
<%
    List<String[]> appointments = (List<String[]>) request.getAttribute("appointments");
%>
<!DOCTYPE html>
<html>
<head>
  <title>Doctor Appointments</title>
  <link href="//maxcdn.bootstrapcdn.com/bootstrap/4.1.1/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
  <h2>My Appointments</h2>

  <table class="table table-bordered">
    <thead>
      <tr>
        <th>ID</th>
        <th>Patient</th>
        <th>Date</th>
        <th>Time</th>
        <th>Notes</th>
        <th>Action</th>
      </tr>
    </thead>
    <tbody>
    <%
      if (appointments != null && !appointments.isEmpty()) {
        for (String[] a : appointments) {
    %>
      <tr>
        <td><%= a[0] %></td>
        <td><%= a[2] %></td>
        <td><%= a[3] %></td>
        <td><%= a[4] %></td>
        <td><%= a[5] %></td>
        <td>
          <form action="doctor-prescriptions.jsp" method="get">
            <input type="hidden" name="appointmentId" value="<%= a[0] %>">
            <input type="hidden" name="patientId" value="<%= a[1] %>">
            <button type="submit" class="btn btn-success">Write Prescription</button>
          </form>
        </td>
      </tr>
    <%
        }
      } else {
    %>
      <tr><td colspan="6">No appointments found.</td></tr>
    <%
      }
    %>
    </tbody>
  </table>
</body>
</html>
