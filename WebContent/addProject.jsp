<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String msg = request.getParameter("msg");
    if ("success".equals(msg)) {
%>
    <p style="color: green; font-weight: bold;">✔ Project added successfully!</p>
<%
    } else if ("exception".equals(msg)) {
%>
    <p style="color: red; font-weight: bold;">❌ Something went wrong. Please try again.</p>
<%
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add New Project</title>
</head>
<body>
    <h2>Add New Project</h2>

    <form action="AddProjectServlet" method="post">
        <label>Scheme Code (sch_code):</label>
        <input type="number" name="sch_code" required><br><br>

        <label>Project Code (proj_code):</label>
        <input type="number" name="proj_code" required><br><br>

        <label>Project Name:</label>
        <input type="text" name="proj_name" required><br><br>

        <label>Start Date:</label>
        <input type="date" name="proj_dateofstart" required><br><br>

        <label>Type:</label>
        <input type="text" name="proj_type" required><br><br>

        <label>Estimate:</label>
        <input type="number" name="proj_estimate" step="0.01" required><br><br>

        <label>Status:</label>
        <input type="text" name="proj_status" required><br><br>

        <label>Executing Agency:</label>
        <input type="text" name="proj_exec_agency" required><br><br>

        <button type="submit">Add Project</button>
    </form>

    <br>
    <a href="admin_dashboard.jsp">⬅ Back to Dashboard</a>
</body>
</html>
