package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.BookDAO;
import com.dao.BookDAOImpl;
import com.model.Book;

public class BookAddServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String name = req.getParameter("name");
        String author = req.getParameter("author");
        String category = req.getParameter("category");
        double price = Double.parseDouble(req.getParameter("price"));
        int qty = Integer.parseInt(req.getParameter("qty"));

        Book b = new Book();
        b.setName(name);
        b.setAuthor(author);
        b.setCategory(category);
        b.setPrice(price);
        b.setQty(qty);

        BookDAO dao = new BookDAOImpl();

        if (dao.addBook(b)) {
            out.print("Book Added Successfully!");
        } else {
            out.print("Error: Book Not Added");
        }
    }
}
