<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.net.URLDecoder" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Scheme</title>
</head>
<body>

<h2>Edit Scheme Details</h2>

<%
    request.setCharacterEncoding("UTF-8");
    String sch_code = request.getParameter("sch_code");
    String sch_name = request.getParameter("sch_name");
    String sch_year = request.getParameter("sch_year");
    String sch_allotment = request.getParameter("sch_allotment");
    String sch_expend = request.getParameter("sch_expend");
    String sch_projects = request.getParameter("sch_projects");
    String sch_proj_status = request.getParameter("sch_proj_status");
    String sch_remarks = request.getParameter("sch_remarks");
%>

<form action="UpdateSchemeServlet" method="post">
    <input type="hidden" name="sch_code" value="<%= sch_code %>" />

    <label>Name:</label><br>
    <input type="text" name="sch_name" value="<%= sch_name %>" required><br><br>

    <label>Year:</label><br>
    <input type="number" name="sch_year" value="<%= sch_year %>" required><br><br>

    <label>Allotment:</label><br>
    <input type="number" step="0.01" name="sch_allotment" value="<%= sch_allotment %>" required><br><br>

    <label>Expenditure:</label><br>
    <input type="number" step="0.01" name="sch_expend" value="<%= sch_expend %>" required><br><br>

    <label>Total Projects:</label><br>
    <input type="number" name="sch_projects" value="<%= sch_projects %>" required><br><br>

    <label>Project Status:</label><br>
    <input type="text" name="sch_proj_status" value="<%= sch_proj_status %>" required><br><br>

    <label>Remarks:</label><br>
    <textarea name="sch_remarks" rows="3" cols="30"><%= sch_remarks %></textarea><br><br>

    <input type="submit" value="Update Scheme">
</form>

<br>
<a href="viewSchemes.jsp">⬅ Back to View</a>

</body>
</html>
