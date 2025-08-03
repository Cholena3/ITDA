<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Projects</title>
</head>
<body>

<h2>📋 All Projects</h2>

<table border="1" cellpadding="10">
    <tr>
        <th>Scheme Code</th>
        <th>Project Code</th>
        <th>Project Name</th>
        <th>Date of Start</th>
        <th>Type</th>
        <th>Estimate</th>
        <th>Status</th>
        <th>Executing Agency</th>
        <th>Edit</th>
    </tr>

    <%
        ArrayList<String[]> projectList = (ArrayList<String[]>) request.getAttribute("projectList");
        if (projectList != null) {
            for (String[] p : projectList) {
    %>
    <tr>
        <td><%= p[0] %></td>
        <td><%= p[1] %></td>
        <td><%= p[2] %></td>
        <td><%= p[3] %></td>
        <td><%= p[4] %></td>
        <td><%= p[5] %></td>
        <td><%= p[6] %></td>
        <td><%= p[7] %></td>
        <td>
            <a href="EditProjectServlet?proj_code=<%= p[1] %>">✏️ Edit</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

<br>
<a href="admin_dashboard.jsp">⬅ Back to Dashboard</a>

</body>
</html>
