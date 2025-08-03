<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Works</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f7f7f7;
            padding: 20px;
        }

        h2 {
            text-align: center;
        }

        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 30px;
            background-color: white;
        }

        th, td {
            border: 1px solid #ccc;
            padding: 10px;
            text-align: center;
        }

        th {
            background-color: #eaeaea;
        }

        a {
            text-decoration: none;
            font-weight: bold;
        }

        .back-link {
            display: block;
            margin-top: 30px;
            text-align: center;
        }
    </style>
</head>
<body>

<h2>🧱 All Works</h2>

<table>
    <tr>
        <th>Project Code</th>
        <th>Work Name</th>
        <th>Status</th>
        <th>Estimate</th>
        <th>Released Amount</th>
        <th>Payment</th>
        <th>Inspection Date</th>
        <th>Remarks</th>
        <th>Edit</th>
    </tr>

    <%
        ArrayList<String[]> workList = (ArrayList<String[]>) request.getAttribute("workList");
        if (workList != null && !workList.isEmpty()) {
            for (String[] w : workList) {
    %>
    <tr>
        <td><%= w[0] %></td>
        <td><%= w[1] %></td>
        <td><%= w[2] %></td>
        <td><%= w[3] %></td>
        <td><%= w[4] %></td>
        <td><%= w[5] %></td>
        <td><%= w[6] %></td>
        <td><%= w[7] %></td>
        <td>
            <a href="EditWorkServlet?proj_code=<%= w[0] %>&work_name=<%= java.net.URLEncoder.encode(w[1], "UTF-8") %>">✏️ Edit</a>
        </td>
    </tr>
    <%
            }
        } else {
    %>
        <tr><td colspan="9">No works found.</td></tr>
    <%
        }
    %>
</table>

<div class="back-link">
    <a href="admin_dashboard.jsp">⬅ Back to Dashboard</a>
</div>

</body>
</html>
