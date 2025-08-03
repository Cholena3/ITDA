package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.itda.utils.DBConnection;

@WebServlet("/ViewProjectsServlet")
public class ViewProjectsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<String[]> projectList = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM project")) {

            while (rs.next()) {
                String[] row = {
                    rs.getString("sch_code"),
                    rs.getString("proj_code"),
                    rs.getString("proj_name"),
                    rs.getString("proj_dateofstart"),
                    rs.getString("proj_type"),
                    rs.getString("proj_estimate"),
                    rs.getString("proj_status"),
                    rs.getString("proj_exec_agency")
                };
                projectList.add(row);
            }

            request.setAttribute("projectList", projectList);
            RequestDispatcher rd = request.getRequestDispatcher("viewProjects.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error loading projects.");
        }
    }
}
