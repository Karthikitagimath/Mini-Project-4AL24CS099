package com.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.*;

import com.dao.MarkDAO;
import com.model.StudentMark;

@WebServlet("/ReportServlet")
public class ReportServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            String marksStr = req.getParameter("marks");
            String subject = req.getParameter("subject");
            String topStr = req.getParameter("top");

            int marks = 0;
            int top = 0;

            // ✅ Safe parsing
            if (marksStr != null && !marksStr.trim().isEmpty()) {
                marks = Integer.parseInt(marksStr);
            }

            if (topStr != null && !topStr.trim().isEmpty()) {
                top = Integer.parseInt(topStr);
            }

            // ✅ Call SINGLE DAO method
            MarkDAO dao = new MarkDAO();
            List<StudentMark> list = dao.getReport(marks, subject, top);

            // ✅ Send data to JSP
            req.setAttribute("list", list);
            req.getRequestDispatcher("report_result.jsp").forward(req, res);

        } catch (NumberFormatException e) {
            res.getWriter().println("Invalid number input!");

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Error generating report");
        }
    }
}