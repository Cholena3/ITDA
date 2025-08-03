package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.itda.utils.DBConnection;

@WebServlet("/UpdateWorkServlet")
public class UpdateWorkServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            int    proj_code        = Integer.parseInt(req.getParameter("proj_code"));
            String work_name        = req.getParameter("work_name");
            String work_status      = req.getParameter("work_status");
            double work_estimate    = Double.parseDouble(req.getParameter("work_estimate"));
            double work_released    = Double.parseDouble(req.getParameter("work_released_amt"));
            double work_payment     = Double.parseDouble(req.getParameter("work_payment"));
            String work_insp_date   = req.getParameter("work_insp_date");
            String work_remarks     = req.getParameter("work_remarks");

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE works SET work_status=?, work_estimate=?, work_released_amt=?, " +
                "work_payment=?, work_insp_date=?, work_remarks=? " +
                "WHERE proj_code=? AND work_name=?");

            ps.setString(1, work_status);
            ps.setDouble(2, work_estimate);
            ps.setDouble(3, work_released);
            ps.setDouble(4, work_payment);
            ps.setString(5, work_insp_date);
            ps.setString(6, work_remarks);
            ps.setInt   (7, proj_code);
            ps.setString(8, work_name);

            ps.executeUpdate();

            res.sendRedirect("ViewWorksServlet?msg=updated");

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("ViewWorksServlet?msg=error");
        }
    }
}
