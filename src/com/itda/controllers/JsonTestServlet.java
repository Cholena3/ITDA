package com.itda.controllers;  // Make sure this matches your project

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import org.json.JSONObject;

@WebServlet("/jsonTest")  // ✅ URL will be /ITDAPROJECT1/jsonTest
public class JsonTestServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");

        JSONObject obj = new JSONObject();
        obj.put("status", "working");
        obj.put("message", "JSON is functional!");

        res.getWriter().write(obj.toString());
    }
}
