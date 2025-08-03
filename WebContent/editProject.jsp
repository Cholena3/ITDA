<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Project</title>
</head>
<body>

<h2>✏️ Edit Project</h2>

<form action="UpdateProjectServlet" method="post">
    <input type="hidden" name="proj_code" value="${proj_code}" />

    Scheme Code: <input type="number" name="sch_code" value="${sch_code}" required><br><br>
    Name: <input type="text" name="proj_name" value="${proj_name}" required><br><br>
    Start Date: <input type="date" name="proj_dateofstart" value="${proj_dateofstart}" required><br><br>
    Type: <input type="text" name="proj_type" value="${proj_type}" required><br><br>
    Estimate (₹): <input type="number" step="0.01" name="proj_estimate" value="${proj_estimate}" required><br><br>
    Status: <input type="text" name="proj_status" value="${proj_status}" required><br><br>
    Executing Agency: <input type="text" name="proj_exec_agency" value="${proj_exec_agency}" required><br><br>

    <button type="submit">✅ Update Project</button>
</form>

<br>
<a href="ViewProjectsServlet">⬅ Back to Projects</a>

</body>
</html>
