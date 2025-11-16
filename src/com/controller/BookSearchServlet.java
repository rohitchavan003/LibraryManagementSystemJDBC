package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BookDAO;
import com.dao.BookDAOImpl;
import com.model.Book;

public class BookSearchServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        BookDAO dao = new BookDAOImpl();

        String name = req.getParameter("name");
        String author = req.getParameter("author");
        String category = req.getParameter("category");

        if (name != null) {
            List books = dao.searchByName(name);
            out.print(books);
        } else if (author != null) {
            List books = dao.searchByAuthor(author);
            out.print(books);
        } else if (category != null) {
            List books = dao.searchByCategory(category);
            out.print(books);
        }
    }
}
