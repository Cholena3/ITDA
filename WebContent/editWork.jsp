<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Work</title>
</head>
<body>

<h2>✏️ Edit Work</h2>

<form action="UpdateWorkServlet" method="post">
    <!-- identifiers (read‑only) -->
    Project Code: <input type="text" name="proj_code" value="${proj_code}" readonly><br><br>
    Work Name:    <input type="text" name="work_name" value="${work_name}" readonly><br><br>

    Status: <input type="text" name="work_status" value="${work_status}" required><br><br>
    Estimate (₹): <input type="number" step="0.01" name="work_estimate" value="${work_estimate}" required><br><br>
    Released Amt (₹): <input type="number" step="0.01" name="work_released_amt" value="${work_released_amt}" required><br><br>
    Payment (₹): <input type="number" step="0.01" name="work_payment" value="${work_payment}" required><br><br>
    Inspection Date: <input type="date" name="work_insp_date" value="${work_insp_date}" required><br><br>
    Remarks:<br>
    <textarea name="work_remarks" rows="3" cols="40">${work_remarks}</textarea><br><br>

    <button type="submit">✅ Update Work</button>
</form>

<br>
<a href="ViewWorksServlet">⬅ Back to Works List</a>

</body>
</html>
