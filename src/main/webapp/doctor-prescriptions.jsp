<%@ page import="java.util.List" %>
<%@ page import="model.Prescription" %>
<%
    String appointmentId = request.getParameter("appointmentId");
    String patientId = request.getParameter("patientId");
    List<Prescription> prescriptions = (List<Prescription>) request.getAttribute("prescriptions");
%>
<!DOCTYPE html>
<html>
<head>
  <title>Write Prescription</title>
  <link href="//maxcdn.bootstrapcdn.com/bootstrap/4.1.1/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
  <h2>Write Prescription</h2>

  <form method="post" action="DoctorPrescriptionsServlet" class="mb-4">
    <input type="hidden" name="appointmentId" value="<%= appointmentId %>">
    <input type="hidden" name="patientId" value="<%= patientId %>">

    <div class="form-group">
      <label>Medicines</label>
      <textarea name="medicines" class="form-control" required></textarea>
    </div>
    <div class="form-group">
      <label>Notes</label>
      <textarea name="notes" class="form-control"></textarea>
    </div>
    <button type="submit" class="btn btn-success">Add Prescription</button>
  </form>
</body>
</html>
