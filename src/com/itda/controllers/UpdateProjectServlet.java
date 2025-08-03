package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.itda.utils.DBConnection;

@WebServlet("/UpdateProjectServlet")
public class UpdateProjectServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            int  proj_code        = Integer.parseInt(req.getParameter("proj_code"));
            int  sch_code         = Integer.parseInt(req.getParameter("sch_code"));
            String proj_name      = req.getParameter("proj_name");
            String start_date     = req.getParameter("proj_dateofstart");
            String proj_type      = req.getParameter("proj_type");
            double proj_estimate  = Double.parseDouble(req.getParameter("proj_estimate"));
            String proj_status    = req.getParameter("proj_status");
            String exec_agency    = req.getParameter("proj_exec_agency");

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
              "UPDATE project SET sch_code=?, proj_name=?, proj_dateofstart=?, proj_type=?, " +
              "proj_estimate=?, proj_status=?, proj_exec_agency=? WHERE proj_code=?");

            ps.setInt   (1, sch_code);
            ps.setString(2, proj_name);
            ps.setString(3, start_date);
            ps.setString(4, proj_type);
            ps.setDouble(5, proj_estimate);
            ps.setString(6, proj_status);
            ps.setString(7, exec_agency);
            ps.setInt   (8, proj_code);

            ps.executeUpdate();

            res.sendRedirect("ViewProjectsServlet?msg=updated");

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("ViewProjectsServlet?msg=error");
        }
    }
}
