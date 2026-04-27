package com.servlet;

import com.dao.MarkDAO;
import com.model.StudentMark;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/AddMarkServlet")
public class AddMarkServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        try {
            // 🔹 Get form data
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String subject = request.getParameter("subject");
            int marks = Integer.parseInt(request.getParameter("marks"));
            String dateStr = request.getParameter("date");

            // 🔹 Convert date
            Date date = Date.valueOf(dateStr);

            // 🔹 Create object
            StudentMark s = new StudentMark(id, name, subject, marks, date);

            MarkDAO dao = new MarkDAO();

            // 🔥 CHECK DUPLICATE ID
            if (dao.isIDExists(id)) {
                response.getWriter().println(
                    "<h3 style='color:red;'>Student ID already exists!</h3>"
                );
                return;
            }

            // 🔥 INSERT DATA
            dao.addMark(s);

            response.getWriter().println(
                "<h3 style='color:green;'>Record Added Successfully!</h3>"
            );

        } catch (NumberFormatException e) {
            response.getWriter().println(
                "<h3 style='color:red;'>Invalid input! ID and Marks must be numbers.</h3>"
            );

        } catch (IllegalArgumentException e) {
            response.getWriter().println(
                "<h3 style='color:red;'>Invalid date format!</h3>"
            );

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println(
                "<h3 style='color:red;'>Error while inserting data!</h3>"
            );
        }
    }
}