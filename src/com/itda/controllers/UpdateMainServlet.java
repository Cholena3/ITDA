package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.itda.utils.DBConnection;

@WebServlet("/UpdateMainServlet")
public class UpdateMainServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            int dist = Integer.parseInt(req.getParameter("main_dist"));
            int block = Integer.parseInt(req.getParameter("main_block"));
            int gp = Integer.parseInt(req.getParameter("main_gp"));
            int vill = Integer.parseInt(req.getParameter("main_vill"));
            int schCode = Integer.parseInt(req.getParameter("main_sch_code"));
            int projCode = Integer.parseInt(req.getParameter("main_proj_code"));
            String progress = req.getParameter("main_progress");
            String inspDate = req.getParameter("main_insp_dt");
            double amtReleased = Double.parseDouble(req.getParameter("main_amt_released"));
            double payment = Double.parseDouble(req.getParameter("main_payment"));
            String remarks = req.getParameter("main_remarks");

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                    "UPDATE main SET main_dist=?, main_block=?, main_gp=?, main_vill=?, main_sch_code=?, " +
                    "main_proj_code=?, main_progress=?, main_insp_dt=?, main_amt_released=?, " +
                    "main_payment=?, main_remarks=? WHERE id=?")) {

                ps.setInt(1, dist);
                ps.setInt(2, block);
                ps.setInt(3, gp);
                ps.setInt(4, vill);
                ps.setInt(5, schCode);
                ps.setInt(6, projCode);
                ps.setString(7, progress);
                ps.setString(8, inspDate);
                ps.setDouble(9, amtReleased);
                ps.setDouble(10, payment);
                ps.setString(11, remarks);
                ps.setInt(12, id);

                ps.executeUpdate();
                res.sendRedirect("ViewMainsServlet?msg=updated");

            } catch (SQLException e) {
                e.printStackTrace();
                res.sendRedirect("ViewMainsServlet?msg=error");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("ViewMainsServlet?msg=invalid");
        }
    }
}
