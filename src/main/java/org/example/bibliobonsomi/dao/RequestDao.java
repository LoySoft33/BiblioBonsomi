package org.example.bibliobonsomi.dao;

import org.example.bibliobonsomi.model.BorrowRequest;
import java.util.List;

public interface RequestDao {
    List<BorrowRequest> findAll();
    List<BorrowRequest> findByStudent(String nomEtudiant, String classe);
    BorrowRequest findById(int id);
    int save(BorrowRequest request);
    int updateStatus(int id, String statut);
}
