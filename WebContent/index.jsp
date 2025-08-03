<%@ page import="java.sql.*" %>
<%@ page import="com.itda.utils.DBConnection" %>
<!DOCTYPE html>
<html>
<head>
    <title>Select Scheme</title>
</head>
<body>
    <h2>Select a Scheme</h2>
    <form action="ProjectServlet" method="post">
        <select name="sch_code">
            <%
                try (Connection conn = DBConnection.getConnection();
                     Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT sch_code, sch_name FROM schemes")) {
                    while (rs.next()) {
                        int code = rs.getInt("sch_code");
                        String name = rs.getString("sch_name");
                        out.println("<option value='" + code + "'>" + name + "</option>");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            %>
        </select>
        <br><br>
        <input type="submit" value="Get Projects">
    </form>
</body>
</html>
