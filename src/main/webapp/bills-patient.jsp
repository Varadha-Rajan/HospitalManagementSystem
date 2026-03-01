<%@ page import="java.util.List" %>
<%@ page import="model.Bill" %>
<%
    List<Bill> bills = (List<Bill>) request.getAttribute("bills");
%>
<!DOCTYPE html>
<html>
<head>
    <title>My Bills</title>
    <link href="//maxcdn.bootstrapcdn.com/bootstrap/4.1.1/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
    <h2>My Bills</h2>
    <table class="table table-bordered">
        <thead>
            <tr>
                <th>Doctor Fee</th>
                <th>Prescription Fee</th>
                <th>Total</th>
                <th>Date</th>
                <th>Download PDF</th>
            </tr>
        </thead>
        <tbody>
        <%
            if (bills != null && !bills.isEmpty()) {
                for (Bill b : bills) {
        %>
            <tr>
                <td><%= b.getDoctorFee() %></td>
                <td><%= b.getPrescriptionFee() %></td>
                <td><%= b.getTotalAmount() %></td>
                <td><%= b.getCreatedAt() %></td>
                <td>
                    <a href="DownloadBillPDF?id=<%= b.getId() %>" class="btn btn-sm btn-success">PDF</a>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr><td colspan="5">No bills found.</td></tr>
        <%
            }
        %>
        </tbody>
    </table>
</body>
</html>
