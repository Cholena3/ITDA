package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.itda.utils.DBConnection;

@WebServlet("/EditProjectServlet")
public class EditProjectServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String projCode = req.getParameter("proj_code");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM project WHERE proj_code = ?")) {

            ps.setInt(1, Integer.parseInt(projCode));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                req.setAttribute("proj_code",       rs.getInt   ("proj_code"));
                req.setAttribute("sch_code",        rs.getInt   ("sch_code"));
                req.setAttribute("proj_name",       rs.getString("proj_name"));
                req.setAttribute("proj_dateofstart",rs.getDate  ("proj_dateofstart"));
                req.setAttribute("proj_type",       rs.getString("proj_type"));
                req.setAttribute("proj_estimate",   rs.getDouble("proj_estimate"));
                req.setAttribute("proj_status",     rs.getString("proj_status"));
                req.setAttribute("proj_exec_agency",rs.getString("proj_exec_agency"));
            }

            RequestDispatcher rd = req.getRequestDispatcher("editProject.jsp");
            rd.forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Unable to load project.");
        }
    }
}
