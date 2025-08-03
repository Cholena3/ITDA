package com.itda.controllers;                 // ✔ make sure package path matches your folders

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;                   // ✔ import ArrayList

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.itda.utils.DBConnection;           // ✔ your helper class

@WebServlet("/ViewMainsServlet")             // URL →  http://localhost:8080/ITDAPROJECT1/ViewMainsServlet
public class ViewMainsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        ArrayList<String[]> mainList = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement  stmt = conn.createStatement();
             ResultSet  rs   = stmt.executeQuery("SELECT * FROM main")) {

            while (rs.next()) {
                String[] row = {
                    rs.getString("id"),
                    rs.getString("main_dist"),
                    rs.getString("main_block"),
                    rs.getString("main_gp"),
                    rs.getString("main_vill"),
                    rs.getString("main_sch_code"),
                    rs.getString("main_proj_code"),
                    rs.getString("main_progress"),
                    String.valueOf(rs.getDate("main_insp_dt")),
                    rs.getString("main_amt_released"),
                    rs.getString("main_payment"),
                    rs.getString("main_remarks")
                };
                mainList.add(row);
            }

            req.setAttribute("mainList", mainList);
            RequestDispatcher rd = req.getRequestDispatcher("manageMain.jsp");
            rd.forward(req, res);

        } catch (Exception e) {               // catches SQL + ClassNotFound + IO
            e.printStackTrace();
            res.getWriter().println("Error loading mains data.");
        }
    }
}
