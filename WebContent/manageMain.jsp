<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Main Records</title>
    <style>
        body {
            font-family: Arial;
            padding: 20px;
            background: #f7f7f7;
        }
        h2 {
            text-align: center;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            margin-top: 30px;
        }
        th, td {
            padding: 8px;
            border: 1px solid #ccc;
            text-align: center;
        }
        th {
            background: #e0e0e0;
        }
        .back-link {
            text-align: center;
            margin-top: 30px;
        }
        a {
            text-decoration: none;
            color: blue;
            font-weight: bold;
        }
    </style>
</head>
<body>

<h2>📋 Main Records</h2>

<table>
    <tr>
        <th>ID</th>
        <th>District</th>
        <th>Block</th>
        <th>GP</th>
        <th>Village</th>
        <th>Scheme Code</th>
        <th>Project Code</th>
        <th>Progress</th>
        <th>Inspection Date</th>
        <th>Amount Released</th>
        <th>Payment</th>
        <th>Remarks</th>
        <th>Edit</th>
    </tr>

<%
    ArrayList<String[]> mainList = (ArrayList<String[]>) request.getAttribute("mainList");
    if (mainList != null && !mainList.isEmpty()) {
        for (String[] m : mainList) {
%>
    <tr>
        <td><%= m[0] %></td>
        <td><%= m[1] %></td>
        <td><%= m[2] %></td>
        <td><%= m[3] %></td>
        <td><%= m[4] %></td>
        <td><%= m[5] %></td>
        <td><%= m[6] %></td>
        <td><%= m[7] %></td>
        <td><%= m[8] %></td>
        <td><%= m[9] %></td>
        <td><%= m[10] %></td>
        <td><%= m[11] %></td>
        <td><a href="EditMainServlet?id=<%= m[0] %>">✏️ Edit</a></td>
        
    </tr>
<%
        }
    } else {
%>
    <tr><td colspan="13">No records found in main table.</td></tr>
<%
    }
%>
</table>

<div class="back-link">
    <a href="admin_dashboard.jsp">⬅ Back to Dashboard</a>
</div>

</body>
</html>
