<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Main Entry</title>
</head>
<body>

<h2>✏️ Edit Main Entry</h2>

<form action="UpdateMainServlet" method="post">
    <input type="hidden" name="id" value="${id}">

    District: <input type="number" name="main_dist" value="${main_dist}" required><br><br>
    Block: <input type="number" name="main_block" value="${main_block}" required><br><br>
    GP: <input type="number" name="main_gp" value="${main_gp}" required><br><br>
    Village: <input type="number" name="main_vill" value="${main_vill}" required><br><br>
    Scheme Code: <input type="number" name="main_sch_code" value="${main_sch_code}" required><br><br>
    Project Code: <input type="number" name="main_proj_code" value="${main_proj_code}" required><br><br>
    Progress: <input type="text" name="main_progress" value="${main_progress}" required><br><br>
    Inspection Date: <input type="date" name="main_insp_dt" value="${main_insp_dt}" required><br><br>
    Amount Released (₹): <input type="number" step="0.01" name="main_amt_released" value="${main_amt_released}" required><br><br>
    Payment (₹): <input type="number" step="0.01" name="main_payment" value="${main_payment}" required><br><br>
    Remarks:<br>
    <textarea name="main_remarks" rows="4" cols="40">${main_remarks}</textarea><br><br>

    <button type="submit">✅ Update Main</button>
</form>

<br>
<a href="ViewMainsServlet">⬅ Back to Main List</a>

</body>
</html>
