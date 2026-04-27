package com.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.*;

import com.dao.MarkDAO;
import com.model.StudentMark;

@WebServlet("/DisplayMarksServlet")
public class DisplayMarksServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 🔹 Get data from DAO
            MarkDAO dao = new MarkDAO();
            List<StudentMark> list = dao.getAllMarks();

            // 🔹 DEBUG (optional)
            System.out.println("Records fetched: " + list.size());

            // 🔹 Set attribute
            request.setAttribute("list", list);

            // 🔹 Forward to JSP
            RequestDispatcher rd = request.getRequestDispatcher("markdisplay.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error fetching records");
        }
    }
}