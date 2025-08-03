package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.itda.utils.DBConnection;

@WebServlet("/ViewWorksServlet")
public class ViewWorksServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        ArrayList<String[]> workList = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM works")) {

            while (rs.next()) {
                String[] row = {
                    rs.getString("proj_code"),
                    rs.getString("work_name"),
                    rs.getString("work_status"),
                    rs.getString("work_estimate"),
                    rs.getString("work_released_amt"),
                    rs.getString("work_payment"),
                    rs.getString("work_insp_date"),
                    rs.getString("work_remarks")
                };
                workList.add(row);
            }

            request.setAttribute("workList", workList);
            RequestDispatcher rd = request.getRequestDispatcher("manageWorks.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error loading works data.");
        }
    }
}
