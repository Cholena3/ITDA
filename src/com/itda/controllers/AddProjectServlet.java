package com.itda.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.itda.utils.DBConnection;

@WebServlet("/AddProjectServlet")
public class AddProjectServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int sch_code = Integer.parseInt(request.getParameter("sch_code"));
            int proj_code = Integer.parseInt(request.getParameter("proj_code"));
            String proj_name = request.getParameter("proj_name");
            String proj_dateofstart = request.getParameter("proj_dateofstart");
            String proj_type = request.getParameter("proj_type");
            double proj_estimate = Double.parseDouble(request.getParameter("proj_estimate"));
            String proj_status = request.getParameter("proj_status");
            String proj_exec_agency = request.getParameter("proj_exec_agency");

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO project (sch_code, proj_code, proj_name, proj_dateofstart, proj_type, proj_estimate, proj_status, proj_exec_agency) VALUES (?, ?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setInt(1, sch_code);
            ps.setInt(2, proj_code);
            ps.setString(3, proj_name);
            ps.setString(4, proj_dateofstart);
            ps.setString(5, proj_type);
            ps.setDouble(6, proj_estimate);
            ps.setString(7, proj_status);
            ps.setString(8, proj_exec_agency);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                response.sendRedirect("addProject.jsp?msg=success");
            } else {
                response.sendRedirect("addProject.jsp?msg=error");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("addProject.jsp?msg=exception");
        }
    }
}
