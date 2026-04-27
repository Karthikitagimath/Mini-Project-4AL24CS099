package com.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

import com.dao.MarkDAO;

@WebServlet("/DeleteMarkServlet")
public class DeleteMarkServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            MarkDAO dao = new MarkDAO();
            dao.deleteMark(id);   // ✅ FIXED

            res.sendRedirect("DisplayMarksServlet");

        } catch (NumberFormatException e) {
            res.getWriter().println("Invalid ID");

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Error deleting record");
        }
    }
}