package com.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.model.Book;
import com.util.DBUtil;

public class BookDAOImpl implements BookDAO {

    Connection con = DBUtil.getConnection();

    @Override
    public boolean addBook(Book b) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO books(name,author,category,price,qty) VALUES(?,?,?,?,?)"
            );
            ps.setString(1, b.getName());
            ps.setString(2, b.getAuthor());
            ps.setString(3, b.getCategory());
            ps.setDouble(4, b.getPrice());
            ps.setInt(5, b.getQty());

            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public boolean updateBook(Book b) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE books SET name=?, author=?, category=?, price=?, qty=? WHERE id=?"
            );
            ps.setString(1, b.getName());
            ps.setString(2, b.getAuthor());
            ps.setString(3, b.getCategory());
            ps.setDouble(4, b.getPrice());
            ps.setInt(5, b.getQty());
            ps.setInt(6, b.getId());

            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public boolean deleteBook(int id) {
        try {
            PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE id=?");
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    @Override
    public Book searchById(int id) {
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Book(
                    rs.getInt(1), rs.getString(2),
                    rs.getString(3), rs.getString(4),
                    rs.getDouble(5), rs.getInt(6)
                );
            }

        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Book> searchByName(String name) {
        List<Book> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE name LIKE ?");
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Book(
                    rs.getInt(1), rs.getString(2),
                    rs.getString(3), rs.getString(4),
                    rs.getDouble(5), rs.getInt(6)
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Book> searchByAuthor(String author) {
        List<Book> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE author LIKE ?");
            ps.setString(1, "%" + author + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Book(
                    rs.getInt(1), rs.getString(2),
                    rs.getString(3), rs.getString(4),
                    rs.getDouble(5), rs.getInt(6)
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Book> searchByCategory(String category) {
        List<Book> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE category LIKE ?");
            ps.setString(1, "%" + category + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Book(
                    rs.getInt(1), rs.getString(2),
                    rs.getString(3), rs.getString(4),
                    rs.getDouble(5), rs.getInt(6)
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Book> listAllBooks() {
        List<Book> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM books");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Book(
                    rs.getInt(1), rs.getString(2),
                    rs.getString(3), rs.getString(4),
                    rs.getDouble(5), rs.getInt(6)
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
