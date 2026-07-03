package org.example.bibliobonsomi.service;

import org.example.bibliobonsomi.model.BorrowRequest;
import java.util.List;

public interface RequestService {
    List<BorrowRequest> getAllRequests();
    List<BorrowRequest> getRequestsForStudent(String nomEtudiant, String classe);
    void createRequest(String nomEtudiant, String classe, int bookId);
    void validateRequest(int requestId);
}
