package controller;

import dao.UserDAO;
import model.User;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet("/login")

public class LoginController extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username=request.getParameter("username");
        String password=request.getParameter("password");

        UserDAO dao=new UserDAO();

        User user=dao.login(username,password);

        if(user!=null){

            HttpSession session=request.getSession();

            session.setAttribute("username",user.getUsername());
            session.setAttribute("role",user.getRole());

            response.sendRedirect("dashboard.jsp");

        }else{

            response.sendRedirect("login.jsp?msg=invalid");
        }
    }
}