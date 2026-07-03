package org.example.bibliobonsomi.service.impl;

import org.example.bibliobonsomi.dao.BookDao;
import org.example.bibliobonsomi.model.Book;
import org.example.bibliobonsomi.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookDao bookDao;

    @Override
    public List<Book> getAllBooks() {
        return bookDao.findAll();
    }

    @Override
    public List<Book> getAvailableBooks() {
        return bookDao.findAvailable();
    }

    @Override
    public Book getBookById(int id) {
        return bookDao.findById(id);
    }

    @Override
    public void addBook(String titre) {
        Book book = new Book();
        book.setTitre(titre);
        book.setDisponible(true);
        bookDao.save(book);
    }

    @Override
    public void markUnavailable(int bookId) {
        bookDao.updateDisponibilite(bookId, false);
    }

    @Override
    public void markAvailable(int bookId) {
        bookDao.updateDisponibilite(bookId, true);
    }
}
