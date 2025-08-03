<%@ page import="java.sql.*, java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>📈 Project Progress Overview</title>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
    <h1>Select Project to View Progress</h1>

    <form>
        <label for="projectSelect">Choose a Project:</label>
        <select id="projectSelect">
            <option value="">-- Select --</option>
            <%
                // Database connection
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/itda", "root", "root");

                PreparedStatement ps = con.prepareStatement("SELECT proj_code, proj_name FROM projects");
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
            %>
                <option value="<%= rs.getInt("proj_code") %>"><%= rs.getString("proj_name") %></option>
            <%
                }
                rs.close(); ps.close(); con.close();
            %>
        </select>
    </form>

    <canvas id="progressChart" width="400" height="400"></canvas>

    <script>
        const ctx = document.getElementById('progressChart').getContext('2d');
        let chart;

        document.getElementById("projectSelect").addEventListener("change", function () {
            const projCode = this.value;
            if (!projCode) return;

            fetch(`getWorkProgress?proj_code=${projCode}`)
                .then(response => response.json())
                .then(data => {
                    const labels = data.map(work => work.work_name);
                    const values = data.map(work => work.work_status === "Completed" ? 1 : 0);  // You can change how values are calculated

                    if (chart) chart.destroy(); // Destroy previous chart

                    chart = new Chart(ctx, {
                        type: 'pie',
                        data: {
                            labels: labels,
                            datasets: [{
                                label: 'Work Progress',
                                data: values,
                                backgroundColor: ['#36A2EB', '#FFCE56', '#FF6384', '#4BC0C0', '#9966FF'],
                            }]
                        }
                    });
                });
        });
    </script>
</body>
</html>
