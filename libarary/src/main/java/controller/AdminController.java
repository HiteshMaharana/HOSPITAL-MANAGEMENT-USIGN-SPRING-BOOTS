package controller;

import dao.UserDAO;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet("/admin")

public class AdminController extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action=request.getParameter("action");

        UserDAO dao=new UserDAO();

        if(action.equals("deleteUser")){

            int id=Integer.parseInt(request.getParameter("id"));

            dao.deleteUser(id);

            response.sendRedirect("dashboard.jsp");
        }
    }
}