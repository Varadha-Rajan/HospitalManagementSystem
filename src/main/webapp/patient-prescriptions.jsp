<%@ page import="java.util.List" %>
<%@ page import="model.Prescription" %>
<%
    List<Prescription> prescriptions = (List<Prescription>) request.getAttribute("prescriptions");
%>
<!DOCTYPE html>
<html>
<head>
  <title>My Prescriptions</title>
  <link href="//maxcdn.bootstrapcdn.com/bootstrap/4.1.1/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
  <h2>My Prescriptions</h2>

  <table class="table table-bordered">
    <thead>
      <tr>
        <th>Medicines</th>
        <th>Notes</th>
        <th>Date</th>
      </tr>
    </thead>
    <tbody>
      <%
        if (prescriptions != null && !prescriptions.isEmpty()) {
          for (Prescription p : prescriptions) {
      %>
        <tr>
          <td><%= p.getMedicines() %></td>
          <td><%= p.getNotes() != null ? p.getNotes() : "-" %></td>
          <td><%= p.getCreatedAt() %></td>
        </tr>
      <%
          }
        } else {
      %>
        <tr><td colspan="3">No prescriptions found.</td></tr>
      <%
        }
      %>
    </tbody>
  </table>
</body>
</html>
