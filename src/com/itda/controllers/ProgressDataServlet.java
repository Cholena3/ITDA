package com.itda.controllers;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.*;
import java.sql.*;
import java.util.*;
import org.json.JSONObject;

import com.itda.utils.DBConnection;

@WebServlet("/ProgressDataServlet")
public class ProgressDataServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Map<String, Integer> progressMap = new HashMap<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT main_progress, COUNT(*) AS count FROM main GROUP BY main_progress")) {

            while (rs.next()) {
                progressMap.put(rs.getString("main_progress"), rs.getInt("count"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JSONObject json = new JSONObject(progressMap);

        response.setContentType("application/json");
        response.getWriter().write(json.toString());
    }
}
