package com.itda.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.itda.utils.DBConnection;

@WebServlet("/AddSchemeServlet")
public class AddSchemeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            System.out.println("🔥 AddSchemeServlet triggered");

            int sch_code = Integer.parseInt(request.getParameter("sch_code"));
            String sch_name = request.getParameter("sch_name");
            int sch_year = Integer.parseInt(request.getParameter("sch_year"));
            double sch_allotment = Double.parseDouble(request.getParameter("sch_allotment"));
            double sch_expend = Double.parseDouble(request.getParameter("sch_expend"));
            int sch_projects = Integer.parseInt(request.getParameter("sch_projects"));
            String sch_proj_status = request.getParameter("sch_proj_status");
            String sch_remarks = request.getParameter("sch_remarks");

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO schemes (sch_code, sch_name, sch_year, sch_allotment, sch_expend, sch_projects, sch_proj_status, sch_remarks) VALUES (?, ?, ?, ?, ?, ?, ?, ?)"
            );

            ps.setInt(1, sch_code);
            ps.setString(2, sch_name);
            ps.setInt(3, sch_year);
            ps.setDouble(4, sch_allotment);
            ps.setDouble(5, sch_expend);
            ps.setInt(6, sch_projects);
            ps.setString(7, sch_proj_status);
            ps.setString(8, sch_remarks);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                response.sendRedirect("addScheme.jsp?msg=success");
            } else {
                response.sendRedirect("addScheme.jsp?msg=error");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("addScheme.jsp?msg=exception");
        }
    }
}

