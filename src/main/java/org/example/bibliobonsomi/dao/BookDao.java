package org.example.bibliobonsomi.dao;

import org.example.bibliobonsomi.model.Book;
import java.util.List;

public interface BookDao {
    List<Book> findAll();
    List<Book> findAvailable();
    Book findById(int id);
    int save(Book book);
    int updateDisponibilite(int id, boolean disponible);
}
