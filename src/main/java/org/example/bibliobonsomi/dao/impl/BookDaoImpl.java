package org.example.bibliobonsomi.dao.impl;

import org.example.bibliobonsomi.dao.BookDao;
import org.example.bibliobonsomi.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class BookDaoImpl implements BookDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Book> rowMapper = new RowMapper<>() {
        @Override
        public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Book(
                    rs.getInt("id"),
                    rs.getString("titre"),
                    rs.getBoolean("disponible")
            );
        }
    };

    @Override
    public List<Book> findAll() {
        return jdbcTemplate.query("SELECT id, titre, disponible FROM books ORDER BY id DESC", rowMapper);
    }

    @Override
    public List<Book> findAvailable() {
        return jdbcTemplate.query("SELECT id, titre, disponible FROM books WHERE disponible = TRUE ORDER BY id DESC", rowMapper);
    }

    @Override
    public Book findById(int id) {
        List<Book> books = jdbcTemplate.query(
                "SELECT id, titre, disponible FROM books WHERE id = ?",
                rowMapper,
                id
        );
        return books.isEmpty() ? null : books.get(0);
    }

    @Override
    public int save(Book book) {
        return jdbcTemplate.update(
                "INSERT INTO books (titre, disponible) VALUES (?, ?)",
                book.getTitre(),
                book.isDisponible()
        );
    }

    @Override
    public int updateDisponibilite(int id, boolean disponible) {
        return jdbcTemplate.update("UPDATE books SET disponible = ? WHERE id = ?", disponible, id);
    }
}
