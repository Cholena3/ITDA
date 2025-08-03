package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.itda.utils.DBConnection;

@WebServlet("/ViewMainServlet")
public class ViewMainServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<String[]> mainList = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM main")) {

            while (rs.next()) {
                String[] row = {
                    String.valueOf(rs.getInt("id")),
                    String.valueOf(rs.getInt("main_dist")),
                    String.valueOf(rs.getInt("main_block")),
                    String.valueOf(rs.getInt("main_gp")),
                    String.valueOf(rs.getInt("main_vill")),
                    String.valueOf(rs.getInt("main_sch_code")),
                    String.valueOf(rs.getInt("main_proj_code")),
                    rs.getString("main_progress"),
                    rs.getString("main_insp_dt"),
                    rs.getString("main_amt_released"),
                    rs.getString("main_payment"),
                    rs.getString("main_remarks")
                };
                mainList.add(row);
            }

            request.setAttribute("mainList", mainList);
            RequestDispatcher rd = request.getRequestDispatcher("manageMain.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error loading main table data.");
        }
    }
}
