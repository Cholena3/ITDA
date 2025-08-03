<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f3f3f3;
            padding: 30px;
        }
        h1 {
            text-align: center;
        }
        .dashboard {
            display: flex;
            flex-direction: column;
            align-items: center;
            gap: 15px;
            margin-top: 30px;
        }
        a.button {
            padding: 10px 25px;
            background-color: #007BFF;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-weight: bold;
        }
        a.button:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>

<h1>Admin Dashboard</h1>

<div class="dashboard">
    <a class="button" href="addScheme.jsp">➕ Add New Scheme</a>
    <a class="button" href="addProject.jsp">➕ Add New Project</a>
    <a class="button" href="ViewWorksServlet">🧱 Manage Works</a>
    <a class="button" href="ViewSchemesServlet">📋 View All Schemes</a>
    <a class="button" href="ViewProjectsServlet">📋 View All Projects</a>
    <a class="button" href="ViewProgressServlet">📊 View Progress Charts</a>
    <a class="button" href="ViewMainsServlet">📂 Manage Mains</a>
    
    <a class="button" href="logout.jsp">🚪 Logout</a>
    
</div>

</body>
</html>
