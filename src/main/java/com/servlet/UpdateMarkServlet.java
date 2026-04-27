package com.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;

import com.dao.MarkDAO;
import com.model.StudentMark;

@WebServlet("/UpdateMarkServlet")
public class UpdateMarkServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");

        try {
            // 🔹 Get parameters safely
            String idStr = req.getParameter("id");
            String name = req.getParameter("name");
            String subject = req.getParameter("subject");
            String marksStr = req.getParameter("marks");
            String dateStr = req.getParameter("date");

            // 🔹 Basic validation
            if (idStr == null || idStr.isEmpty() ||
                name == null || name.isEmpty() ||
                subject == null || subject.isEmpty() ||
                marksStr == null || marksStr.isEmpty() ||
                dateStr == null || dateStr.isEmpty()) {

                res.getWriter().println("<h3 style='color:red;'>All fields are required!</h3>");
                return;
            }

            int id = Integer.parseInt(idStr);
            int marks = Integer.parseInt(marksStr);
            Date date = Date.valueOf(dateStr);

            // 🔹 Create object
            StudentMark s = new StudentMark(id, name, subject, marks, date);

            // 🔹 Update
            MarkDAO dao = new MarkDAO();
            dao.updateMark(s);   // ✅ FIXED

            res.getWriter().println("<h3 style='color:green;'>Record Updated Successfully!</h3>");

            // Optional redirect after 2 seconds
            res.setHeader("Refresh", "2; URL=DisplayMarksServlet");

        } catch (NumberFormatException e) {
            res.getWriter().println("<h3 style='color:red;'>Invalid number format!</h3>");

        } catch (IllegalArgumentException e) {
            res.getWriter().println("<h3 style='color:red;'>Invalid date format!</h3>");

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("<h3 style='color:red;'>Error updating record!</h3>");
        }
    }
}