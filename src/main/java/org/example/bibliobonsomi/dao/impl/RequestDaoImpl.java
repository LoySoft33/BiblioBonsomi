package org.example.bibliobonsomi.dao.impl;

import org.example.bibliobonsomi.dao.RequestDao;
import org.example.bibliobonsomi.model.BorrowRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class RequestDaoImpl implements RequestDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<BorrowRequest> rowMapper = new RowMapper<>() {
        @Override
        public BorrowRequest mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new BorrowRequest(
                    rs.getInt("id"),
                    rs.getString("nom_etudiant"),
                    rs.getString("classe"),
                    rs.getInt("book_id"),
                    rs.getString("book_titre"),
                    rs.getString("statut")
            );
        }
    };

    @Override
    public List<BorrowRequest> findAll() {
        String sql = """
                SELECT r.id, r.nom_etudiant, r.classe, r.book_id, b.titre AS book_titre, r.statut
                FROM requests r
                JOIN books b ON b.id = r.book_id
                ORDER BY r.id DESC
                """;
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public List<BorrowRequest> findByStudent(String nomEtudiant, String classe) {
        String sql = """
                SELECT r.id, r.nom_etudiant, r.classe, r.book_id, b.titre AS book_titre, r.statut
                FROM requests r
                JOIN books b ON b.id = r.book_id
                WHERE r.nom_etudiant = ? AND r.classe = ?
                ORDER BY r.id DESC
                """;
        return jdbcTemplate.query(sql, rowMapper, nomEtudiant, classe);
    }

    @Override
    public BorrowRequest findById(int id) {
        String sql = """
                SELECT r.id, r.nom_etudiant, r.classe, r.book_id, b.titre AS book_titre, r.statut
                FROM requests r
                JOIN books b ON b.id = r.book_id
                WHERE r.id = ?
                """;
        List<BorrowRequest> requests = jdbcTemplate.query(sql, rowMapper, id);
        return requests.isEmpty() ? null : requests.get(0);
    }

    @Override
    public int save(BorrowRequest request) {
        return jdbcTemplate.update(
                "INSERT INTO requests (nom_etudiant, classe, book_id, statut) VALUES (?, ?, ?, ?)",
                request.getNomEtudiant(),
                request.getClasse(),
                request.getBookId(),
                request.getStatut()
        );
    }

    @Override
    public int updateStatus(int id, String statut) {
        return jdbcTemplate.update("UPDATE requests SET statut = ? WHERE id = ?", statut, id);
    }
}
