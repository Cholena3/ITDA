package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.itda.utils.DBConnection;

@WebServlet("/ViewSchemesServlet")
public class ViewSchemesServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<String[]> schemeList = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM schemes")) {

            while (rs.next()) {
                String[] row = {
                    rs.getString("sch_code"),
                    rs.getString("sch_name"),
                    rs.getString("sch_year"),
                    rs.getString("sch_allotment"),
                    rs.getString("sch_expend"),
                    rs.getString("sch_projects"),
                    rs.getString("sch_proj_status"),
                    rs.getString("sch_remarks")
                };
                schemeList.add(row);
            }

            request.setAttribute("schemeList", schemeList);
            RequestDispatcher rd = request.getRequestDispatcher("viewSchemes.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error loading schemes.");
        }
    }
}
