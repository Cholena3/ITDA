package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import org.json.JSONArray;
import org.json.JSONObject;

@WebServlet("/getWorkProgress")
public class GetWorkProgressServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int projCode = Integer.parseInt(request.getParameter("proj_code"));
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        JSONArray jsonArray = new JSONArray();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/itda", "root", "root");

            PreparedStatement ps = conn.prepareStatement(
                "SELECT work_name, work_status FROM works WHERE proj_code = ?"
            );
            ps.setInt(1, projCode);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                JSONObject obj = new JSONObject();
                obj.put("work_name", rs.getString("work_name"));
                obj.put("work_status", rs.getString("work_status"));
                jsonArray.put(obj);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.getWriter().print(jsonArray.toString());
    }
}
