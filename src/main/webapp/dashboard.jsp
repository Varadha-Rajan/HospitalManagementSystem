<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp?error=Please+login+first");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Patient Dashboard</title>
    <link rel="stylesheet" href="appointments.css">
</head>
<body>
    <h2>Welcome, <%= user.getFname() %> <%= user.getLname() %> (Patient)</h2>

    <nav>
        <ul>
            <li><a href="Doctors">Book Appointment</a></li>
            <li><a href="ViewAppointments">My Appointments</a></li>
            <li><a href="PatientPrescriptionsServlet">My Prescriptions</a></li>
            
            <!-- ✅ NEW: Billing module link -->
            <li><a href="patient-bills.jsp">My Bills</a></li>
            
            <li><a href="LogoutServlet">Logout</a></li>
        </ul>
    </nav>

    <div class="dashboard-content">
        <p>This is your patient dashboard. Click "Book Appointment" to schedule a visit with a doctor.</p>
    </div>
</body>
</html>
