<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Appointment" %>

<%
    // Use existing JSP implicit "session"
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp?error=Please+login");
        return;
    }

    // Get appointments list from request attribute
    List<Appointment> appointments = (List<Appointment>) request.getAttribute("appointments");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Appointments</title>
    <link rel="stylesheet" href="appointments.css">
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }
        h2 { color: #333; }
        nav ul { list-style: none; padding: 0; }
        nav li { display: inline; margin-right: 15px; }
        nav a { text-decoration: none; color: #007BFF; }
        nav a:hover { text-decoration: underline; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; background: #fff; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background-color: #007BFF; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
    </style>
</head>
<body>
    <h2>My Appointments</h2>

    <nav>
        <ul>
            <li><a href="dashboard.jsp">Dashboard</a></li>
            <li><a href="Doctors">Book Appointment</a></li>
            <li><a href="LogoutServlet">Logout</a></li>
        </ul>
    </nav>

    <table>
        <thead>
            <tr>
                <th>Date</th>
                <th>Time</th>
                <th>Doctor ID</th>
                <th>Specialization</th>
                <th>Notes</th>
            </tr>
        </thead>
        <tbody>
            <%
                if (appointments != null && !appointments.isEmpty()) {
                    for (Appointment a : appointments) {
            %>
                        <tr>
                            <td><%= a.getAppointmentDate() %></td>
                            <td><%= a.getAppointmentTime() %></td>
                            <td><%= a.getDoctorId() %></td>
                            
                            <td><%= a.getSpecialization() %></td>
                            <td><%= (a.getNotes() != null && !a.getNotes().isEmpty()) ? a.getNotes() : "-" %></td>
                        </tr>
            <%
                    }
                } else {
            %>
                    <tr>
                        <td colspan="5" style="text-align:center;">No appointments found</td>
                    </tr>
            <%
                }
            %>
        </tbody>
    </table>
</body>
</html>
