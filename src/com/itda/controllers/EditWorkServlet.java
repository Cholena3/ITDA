package com.itda.controllers;

import java.io.IOException;
import java.net.URLDecoder;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.itda.utils.DBConnection;

@WebServlet("/EditWorkServlet")
public class EditWorkServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int    projCode = Integer.parseInt(req.getParameter("proj_code"));
        String workName = URLDecoder.decode(req.getParameter("work_name"), "UTF-8");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM works WHERE proj_code = ? AND work_name = ?")) {

            ps.setInt   (1, projCode);
            ps.setString(2, workName);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                req.setAttribute("proj_code",          rs.getInt   ("proj_code"));
                req.setAttribute("work_name",          rs.getString("work_name"));
                req.setAttribute("work_status",        rs.getString("work_status"));
                req.setAttribute("work_estimate",      rs.getDouble("work_estimate"));
                req.setAttribute("work_released_amt",  rs.getDouble("work_released_amt"));
                req.setAttribute("work_payment",       rs.getDouble("work_payment"));
                req.setAttribute("work_insp_date",     rs.getDate  ("work_insp_date"));
                req.setAttribute("work_remarks",       rs.getString("work_remarks"));
            }

            RequestDispatcher rd = req.getRequestDispatcher("editWork.jsp");
            rd.forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Unable to load work record.");
        }
    }
}
