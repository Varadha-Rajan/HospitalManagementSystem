<%@page import="dao.BillDAO,java.sql.ResultSet"%>
<%@page import="model.User"%>
<%
  User u = (User) session.getAttribute("user");
  if (u == null || !"PATIENT".equals(u.getRole())) {
      response.sendRedirect("login.jsp");
      return;
  }
  ResultSet rs = BillDAO.getBillsByPatient(u.getId());
%>

<!DOCTYPE html>
<html>
<head>
  <title>My Bills</title>
  <link rel="stylesheet" href="/style1.css">
  <style>
  /* app.css — Hospital Management System (billing + dashboard) */

/* ---------- Global ---------- */
:root{
  --primary: #2b6db3;      /* blue */
  --accent: #2ecc71;       /* green */
  --muted: #6c757d;
  --bg: #f7f9fb;
  --card: #ffffff;
  --radius: 8px;
}

*{box-sizing:border-box}
body{
  font-family: "Helvetica Neue", Arial, sans-serif;
  margin:0;
  padding:0;
  background: var(--bg);
  color:#222;
  line-height:1.5;
}

/* ---------- Layout container ---------- */
.container{
  max-width: 1060px;
  margin: 36px auto;
  padding: 24px;
}

/* ---------- Header ---------- */
h2, h3 {
  color: #12263a;
  margin: 0 0 18px 0;
  font-weight: 600;
}

nav ul{
  list-style:none;
  padding:0;
  margin:12px 0 20px 0;
  display:flex;
  gap:12px;
  flex-wrap:wrap;
}
nav a{
  text-decoration:none;
  color:var(--primary);
  padding:8px 12px;
  border-radius:6px;
}
nav a:hover{ background: rgba(43,109,179,0.06); }

/* ---------- Card ---------- */
.card{
  background: var(--card);
  border-radius: var(--radius);
  box-shadow: 0 6px 18px rgba(18,38,58,0.06);
  padding:18px;
  margin-bottom:18px;
}

/* ---------- Form styles (bill-generate.jsp) ---------- */
.form-group{
  margin-bottom:14px;
}
label{
  display:block;
  margin-bottom:6px;
  font-weight:500;
  color:#2b3b4a;
}
input[type="text"],
input[type="number"],
input[type="date"],
input[type="time"],
textarea,
select{
  width:100%;
  padding:10px 12px;
  border:1px solid #e0e6ef;
  border-radius:6px;
  background:#fff;
  font-size:14px;
  outline:none;
  transition: box-shadow .15s, border-color .15s;
}
input:focus, textarea:focus, select:focus{
  box-shadow: 0 6px 18px rgba(43,109,179,0.06);
  border-color: var(--primary);
}

textarea{ min-height:120px; resize:vertical; }

/* ---------- Buttons ---------- */
.btn{
  display:inline-block;
  padding:10px 16px;
  border-radius:6px;
  cursor:pointer;
  text-decoration:none;
  border:none;
  font-weight:600;
  font-size:14px;
}
.btn-primary{ background:var(--primary); color:#fff; }
.btn-success{ background:var(--accent); color:#fff; }
.btn-ghost{ background:transparent; color:var(--primary); border:1px solid rgba(43,109,179,0.12); }

/* small */
.btn-sm{ padding:6px 10px; font-size:13px; }

/* ---------- Table (patient-bills.jsp) ---------- */
.table {
  width:100%;
  border-collapse:collapse;
  margin-top:12px;
}
.table th, .table td{
  padding:12px 14px;
  border-bottom:1px solid #eef2f6;
  text-align:left;
  vertical-align:middle;
  font-size:14px;
}
.table thead th{
  background:#fbfdff;
  color:#2b3b4a;
  font-weight:700;
}
.table tbody tr:hover{ background:#fbfcff; }

/* small labels */
.badge{
  display:inline-block;
  padding:6px 10px;
  border-radius:999px;
  font-size:13px;
  color:#fff;
}
.badge-paid{ background:var(--accent); }
.badge-pending{ background:#f7b500; }

/* ---------- Responsive ---------- */
@media (max-width:820px){
  .container{ padding:16px; }
  nav ul{ gap:8px; }
  .table th, .table td{ padding:10px 8px; font-size:13px; }
  input, textarea{ font-size:13px; padding:8px 10px; }
}

/* ---------- Utility ---------- */
.mt-2{ margin-top:8px; }
.mt-3{ margin-top:12px; }
.mb-1{ margin-bottom:6px; }
.center{ text-align:center; }
  
  </style>
</head>
<body>
  <h3>My Bills</h3>
  <table border="1" cellpadding="10">
    <tr><th>ID</th><th>Doctor</th><th>Amount</th><th>Date</th></tr>
    <%
      while (rs.next()) {
    %>
      <tr>
        <td><%= rs.getInt("id") %></td>
        <td><%= rs.getInt("doctor_id") %></td>
        <td>₹<%= rs.getDouble("total_amount") %></td>
        <td><%= rs.getTimestamp("created_at") %></td>
        <td><a href="bills/bill_<%= rs.getInt("id") %>.pdf" target="_blank" class="btn btn-sm btn-success">Download PDF</a></td>
        
      </tr>
    <%
      }
    %>
  </table>
</body>
</html>
