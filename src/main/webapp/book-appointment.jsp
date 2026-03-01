<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.User" %>

<%
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp?error=Please+login");
        return;
    }
    List<User> doctors = (List<User>) request.getAttribute("doctors");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Book Appointment</title>
    <link rel="stylesheet" href="css/appointments.css">
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background: #f7f9fc; }
        form { background: #fff; padding: 20px; border-radius: 8px; max-width: 520px; margin: auto; box-shadow: 0 2px 6px rgba(0,0,0,0.08); }
        label { display:block; margin-bottom:10px; font-weight:600; }
        select, input, textarea { width:100%; padding:8px; margin-top:6px; border-radius:4px; border:1px solid #ccc; box-sizing:border-box; }
        button { margin-top:12px; padding:10px 14px; border-radius:6px; background:#007bff; color:#fff; border:none; cursor:pointer; }
        #avail-msg { margin-top:8px; font-weight:600; display:block; }
    </style>

    <script>
    function updateSpecialization() {
        var sel = document.getElementById('doctorId');
        var hiddenSpec = document.getElementById('specialization');
        if (!sel) return;
        var opt = sel.options[sel.selectedIndex];
        if (opt && opt.dataset) {
            hiddenSpec.value = opt.dataset.spec || "";
        } else {
            hiddenSpec.value = "";
        }
    }

    async function checkAvailability() {
        updateSpecialization();
        var doctorId = document.getElementById('doctorId').value;
        var date = document.getElementById('date').value;
        var time = document.getElementById('time').value;
        if (!doctorId || !date || !time) return;
        try {
            var res = await fetch('CheckAvailability?doctorId=' + encodeURIComponent(doctorId)
                                 + '&date=' + encodeURIComponent(date)
                                 + '&time=' + encodeURIComponent(time));
            var data = await res.json();
            var msg = document.getElementById('avail-msg');
            if (data && data.available) {
                msg.textContent = "Slot available";
                msg.style.color = "green";
            } else {
                msg.textContent = "Slot not available";
                msg.style.color = "red";
            }
        } catch (e) {
            console.error(e);
        }
    }

    function validateForm() {
        updateSpecialization();
        var doctor = document.getElementById('doctorId').value;
        var date = document.getElementById('date').value;
        var time = document.getElementById('time').value;
        if (!doctor) { alert('Please select a doctor'); return false; }
        if (!date || !time) { alert('Please select date and time'); return false; }
        var d = new Date(date + 'T' + time);
        if (d < new Date()) { alert('Cannot book past date/time'); return false; }
        return true;
    }
    </script>
</head>
<body>
  <h2 style="text-align:center;">Book Appointment</h2>

  <form method="post" action="BookAppointmentServlet" onsubmit="return validateForm()">
    <label for="doctorId">Doctor</label>
    <select id="doctorId" name="doctorId" onchange="checkAvailability();">
      <option value="">Select doctor</option>
      <% if (doctors != null) {
           for (User d : doctors) {
               String spec = d.getSpec() != null ? d.getSpec() : "";
      %>
        <option value="<%= d.getId() %>" data-spec="<%= spec %>">
            <%= d.getFname() %> <%= d.getLname() %> - <%= spec %>
        </option>
      <%     }
         } %>
    </select>

    <input type="hidden" id="specialization" name="specialization" value="">

    <label for="date">Date</label>
    <input type="date" id="date" name="date" onchange="checkAvailability()" required>

    <label for="time">Time</label>
    <input type="time" id="time" name="time" onchange="checkAvailability()" required>

    <span id="avail-msg"></span>

    <label for="notes">Notes</label>
    <textarea id="notes" name="notes" rows="3" placeholder="Any additional information..."></textarea>

    <button type="submit">Book Appointment</button>
  </form>
</body>
</html>
