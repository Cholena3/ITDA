package com.itda.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.itda.utils.DBConnection;

@WebServlet("/UpdateSchemeServlet")
public class UpdateSchemeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int sch_code = Integer.parseInt(request.getParameter("sch_code"));
            String sch_name = request.getParameter("sch_name");
            int sch_year = Integer.parseInt(request.getParameter("sch_year"));
            double sch_allotment = Double.parseDouble(request.getParameter("sch_allotment"));
            double sch_expend = Double.parseDouble(request.getParameter("sch_expend"));
            int sch_projects = Integer.parseInt(request.getParameter("sch_projects"));
            String sch_proj_status = request.getParameter("sch_proj_status");
            String sch_remarks = request.getParameter("sch_remarks");

            Connection conn = DBConnection.getConnection();
            String sql = "UPDATE schemes SET sch_name=?, sch_year=?, sch_allotment=?, sch_expend=?, sch_projects=?, sch_proj_status=?, sch_remarks=? WHERE sch_code=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, sch_name);
            ps.setInt(2, sch_year);
            ps.setDouble(3, sch_allotment);
            ps.setDouble(4, sch_expend);
            ps.setInt(5, sch_projects);
            ps.setString(6, sch_proj_status);
            ps.setString(7, sch_remarks);
            ps.setInt(8, sch_code);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                response.sendRedirect("ViewSchemesServlet");
            } else {
                response.sendRedirect("ViewSchemesServlet");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewSchemes.jsp?msg=exception");
        }
    }
}
