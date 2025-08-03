package com.itda.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.itda.utils.DBConnection;

@WebServlet("/ViewProgressServlet")
public class ViewProgressServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        StringBuilder labels = new StringBuilder();
        StringBuilder values = new StringBuilder();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT main_progress, COUNT(*) AS count FROM main GROUP BY main_progress")) {

            while (rs.next()) {
                labels.append("\"").append(rs.getString("main_progress")).append("\"").append(",");
                values.append(rs.getInt("count")).append(",");
            }

            // Remove trailing commas
            if (labels.length() > 0) labels.setLength(labels.length() - 1);
            if (values.length() > 0) values.setLength(values.length() - 1);

            req.setAttribute("labels", labels.toString());
            req.setAttribute("values", values.toString());

            req.getRequestDispatcher("viewProgress.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Failed to fetch progress data.");
        }
    }
}
