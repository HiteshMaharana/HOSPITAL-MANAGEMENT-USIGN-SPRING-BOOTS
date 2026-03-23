package controller;

import dao.BookDAO;
import model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/book")

public class BookController extends HttpServlet {

    // Show books page
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        BookDAO dao = new BookDAO();

        List<Book> books = dao.getAllBooks();

        request.setAttribute("books", books);

        request.getRequestDispatcher("book.jsp")
                .forward(request, response);
    }


    // Handle add, delete, issue
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        BookDAO dao = new BookDAO();

        // ADD BOOK
        if ("add".equals(action)) {

            String title = request.getParameter("title");
            String author = request.getParameter("author");

            Book book = new Book();
            book.setTitle(title);
            book.setAuthor(author);

            dao.addBook(book);

            response.sendRedirect("book");
        }

        // DELETE BOOK
        else if ("delete".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            dao.deleteBook(id);

            response.sendRedirect("book");
        }

        // ISSUE BOOK
        else if ("issue".equals(action)) {

            String username =
                    (String) request.getSession().getAttribute("username");

            dao.issueBook(username);

            response.sendRedirect("book");
        }
    }
}