<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.ArrayList"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Schemes</title>
</head>
<body>
    <h2>All Schemes</h2>

    <table border="1" cellpadding="10">
        <tr>
            <th>Code</th>
            <th>Name</th>
            <th>Year</th>
            <th>Allotment</th>
            <th>Expenditure</th>
            <th>Projects</th>
            <th>Status</th>
            <th>Remarks</th>
            <th>Delete</th>
        </tr>

        <%
            ArrayList<String[]> schemeList = (ArrayList<String[]>) request.getAttribute("schemeList");
            if (schemeList != null) {
                for (String[] s : schemeList) {
        %>
        <tr>
            <td><%= s[0] %></td>
            <td><%= s[1] %></td>
            <td><%= s[2] %></td>
            <td><%= s[3] %></td>
            <td><%= s[4] %></td>
            <td><%= s[5] %></td>
            <td><%= s[6] %></td>
            <td><%= s[7] %></td>
            <td>
    <a href="editScheme.jsp?sch_code=<%= s[0] %>&sch_name=<%= s[1] %>&sch_year=<%= s[2] %>&sch_allotment=<%= s[3] %>&sch_expend=<%= s[4] %>&sch_projects=<%= s[5] %>&sch_proj_status=<%= s[6] %>&sch_remarks=<%= s[7] %>">Edit</a> </td>

        </tr>
        <% }} %>
    </table>

    <br>
    <a href="admin_dashboard.jsp">⬅ Back to Dashboard</a>
</body>
</html>
