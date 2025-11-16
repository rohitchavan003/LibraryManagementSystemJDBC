package com.dao;

import java.util.List;
import com.model.Book;

public interface BookDAO {
    boolean addBook(Book b);
    boolean updateBook(Book b);
    boolean deleteBook(int id);

    Book searchById(int id);
    List<Book> searchByName(String name);
    List<Book> searchByAuthor(String author);
    List<Book> searchByCategory(String category);

    List<Book> listAllBooks();
}
