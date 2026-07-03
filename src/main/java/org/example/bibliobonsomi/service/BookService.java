package org.example.bibliobonsomi.service;

import org.example.bibliobonsomi.model.Book;
import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    List<Book> getAvailableBooks();
    Book getBookById(int id);
    void addBook(String titre);
    void markUnavailable(int bookId);
    void markAvailable(int bookId);
}
