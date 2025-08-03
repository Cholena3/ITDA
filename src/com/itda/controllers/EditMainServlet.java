/*package com.itda.controllers;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.itda.utils.DBConnection;

@WebServlet("/EditMainServlet")
public class EditMainServlet extends HttpServlet {
    /**
	 * 
	 */
	/*private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM main WHERE id = ?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                req.setAttribute("id",                 rs.getInt("id"));
                req.setAttribute("main_dist",         rs.getInt("main_dist"));
                req.setAttribute("main_block",        rs.getInt("main_block"));
                req.setAttribute("main_gp",           rs.getInt("main_gp"));
                req.setAttribute("main_vill",         rs.getInt("main_vill"));
                req.setAttribute("main_sch_code",     rs.getInt("main_sch_code"));
                req.setAttribute("main_proj_code",    rs.getInt("main_proj_code"));
                req.setAttribute("main_progress",     rs.getString("main_progress"));
                req.setAttribute("main_insp_dt",      rs.getDate("main_insp_dt"));
                req.setAttribute("main_amt_released", rs.getDouble("main_amt_released"));
                req.setAttribute("main_payment",      rs.getDouble("main_payment"));
                req.setAttribute("main_remarks",      rs.getString("main_remarks"));
            }

            RequestDispatcher rd = req.getRequestDispatcher("EditMainServlet.jsp");
            rd.forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Unable to load main record.");
        }
    }
}*/
package com.itda.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.itda.utils.DBConnection;

@WebServlet("/EditMainServlet")
public class EditMainServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM main WHERE id = ?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                req.setAttribute("id", rs.getInt("id"));
                req.setAttribute("main_dist", rs.getInt("main_dist"));
                req.setAttribute("main_block", rs.getInt("main_block"));
                req.setAttribute("main_gp", rs.getInt("main_gp"));
                req.setAttribute("main_vill", rs.getInt("main_vill"));
                req.setAttribute("main_sch_code", rs.getInt("main_sch_code"));
                req.setAttribute("main_proj_code", rs.getInt("main_proj_code"));
                req.setAttribute("main_progress", rs.getString("main_progress"));
                req.setAttribute("main_insp_dt", rs.getDate("main_insp_dt"));
                req.setAttribute("main_amt_released", rs.getDouble("main_amt_released"));
                req.setAttribute("main_payment", rs.getDouble("main_payment"));
                req.setAttribute("main_remarks", rs.getString("main_remarks"));
            }

            req.getRequestDispatcher("editMain.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Error loading main entry.");
        }
    }
}
