<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Appointment" %>

<%
    // session check (optional - remove if you handle elsewhere)
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp?error=Please+login");
        return;
    }

    List<Appointment> list = (List<Appointment>) request.getAttribute("appointments");
    String msg = request.getParameter("msg");
    String err = request.getParameter("error");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Appointments</title>
    <link rel="stylesheet" href="appointments.css">
</head>
<body>
    <h2>Your Appointments</h2>

    <% if (msg != null) { %>
        <div class="msg"><%= msg %></div>
    <% } %>
    <% if (err != null) { %>
        <div class="error"><%= err %></div>
    <% } %>

    <table class="appt-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Doctor</th>
          <th>Spec</th>
          <th>Date</th>
          <th>Time</th>
          <th>Status</th>
          <th>Action</th>
        </tr>
      </thead>
      <tbody>
      <%
        if (list != null && !list.isEmpty()) {
            for (Appointment a : list) {
      %>
        <tr>
          <td><%= a.getId() %></td>
          <td><%= a.getDoctorName() != null ? a.getDoctorName() : a.getDoctorId() %></td>
          <td><%= a.getSpecialization() != null ? a.getSpecialization() : "-" %></td>
          <td><%= a.getAppointmentDate() %></td>
          <td><%= a.getAppointmentTime() %></td>
          <td><%= a.getStatus() %></td>
          <td>
            <% if ("SCHEDULED".equalsIgnoreCase(a.getStatus())) { %>
                <form method="post" action="CancelAppointment" style="display:inline">
                  <input type="hidden" name="appointmentId" value="<%= a.getId() %>" />
                  <button type="submit" onclick="return confirm('Cancel this appointment?')">Cancel</button>
                </form>
            <% } else { %>
            
                <span>-</span>
               
            <% } %>
          
          </td>
        </tr>
      <%
            }
        } else {
      %>
        <tr><td colspan="7">No appointments found.</td></tr>
      <% } %>
      </tbody>
    </table>
</body>
</html>
