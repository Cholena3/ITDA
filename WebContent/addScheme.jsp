<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add New Scheme</title>
</head>
<body>
    <h2>Add New Scheme</h2>

    <form action="AddSchemeServlet" method="post">
    <input type="text" name="sch_code" placeholder="Scheme Code" />
    <input type="text" name="sch_name" placeholder="Scheme Name" />
    <input type="text" name="sch_year" placeholder="Year" />
    <input type="text" name="sch_allotment" placeholder="Total Allotment" />
    <input type="text" name="sch_expend" placeholder="Expenditure" />
    <input type="text" name="sch_projects" placeholder="No. of Projects" />
    <input type="text" name="sch_proj_status" placeholder="Status" />
    <textarea name="sch_remarks" placeholder="Remarks"></textarea>
    <input type="submit" value="Add Scheme" />
</form>
    

    <br>
    <a href="admin_dashboard.jsp">⬅ Back to Dashboard</a>

</body>
</html>
