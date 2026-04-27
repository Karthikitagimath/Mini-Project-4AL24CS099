package com.servlet;

import javax.servlet.http.*;
import java.io.*;

public class ReportCriteriaServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.sendRedirect("report_form.jsp");
    }
}