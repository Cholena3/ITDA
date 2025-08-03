package com.itda.controllers;

import java.io.IOException;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.itda.utils.DBConnection;

@WebServlet("/DeleteSchemeServlet")
public class DeleteSchemeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String schCode = request.getParameter("sch_code");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM schemes WHERE sch_code = ?")) {
            ps.setInt(1, Integer.parseInt(schCode));
            ps.executeUpdate();
            response.sendRedirect("ViewSchemesServlet");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Failed to delete.");
        }
    }
}

