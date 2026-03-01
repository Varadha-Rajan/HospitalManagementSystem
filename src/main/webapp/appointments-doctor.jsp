<%@ page import="java.util.List" %>
<%@ page import="model.Appointment" %>
<%
  List<Appointment> list = (List<Appointment>) request.getAttribute("appointments");
%>
<h2>Assigned Appointments</h2>
<link rel="stylesheet" href="appointments.css">

<table class="appt-table">
<thead><tr><th>ID</th><th>Patient ID</th><th>Date</th><th>Time</th><th>Notes</th><th>Status</th></tr></thead>
<tbody>
<% if (list != null) {
     for (Appointment a : list) { %>
       <tr>
         <td><%=a.getId()%></td>
         <td><%=a.getPatientId()%></td>
         <td><%=a.getAppointmentDate()%></td>
         <td><%=a.getAppointmentTime()%></td>
         <td><%=a.getNotes()%></td>
         <td><%=a.getStatus()%></td>
       </tr>
<%   }
   } else { %>
     <tr><td colspan="6">No appointments.</td></tr>
<% } %>
</tbody>
</table>
