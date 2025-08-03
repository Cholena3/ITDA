package com.itda.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.itda.utils.DBConnection;

@WebServlet("/DeleteProjectServlet")
public class DeleteProjectServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String proj_code = request.getParameter("proj_code");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM project WHERE proj_code = ?")) {

            pstmt.setInt(1, Integer.parseInt(proj_code));
            int rowsDeleted = pstmt.executeUpdate();

            if (rowsDeleted > 0) {
                response.sendRedirect("ViewProjectsServlet?msg=deleted");
            } else {
                response.sendRedirect("ViewProjectsServlet?msg=notfound");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ViewProjectsServlet?msg=error");
        }
    }
}
