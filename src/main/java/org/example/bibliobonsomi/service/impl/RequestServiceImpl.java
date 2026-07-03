package org.example.bibliobonsomi.service.impl;

import org.example.bibliobonsomi.dao.RequestDao;
import org.example.bibliobonsomi.service.BookService;
import org.example.bibliobonsomi.service.RequestService;
import org.example.bibliobonsomi.model.BorrowRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestServiceImpl implements RequestService {

    public static final String EN_ATTENTE = "EN_ATTENTE";
    public static final String VALIDE = "VALIDÉ";

    @Autowired
    private RequestDao requestDao;

    @Autowired
    private BookService bookService;

    @Override
    public List<BorrowRequest> getAllRequests() {
        return requestDao.findAll();
    }

    @Override
    public List<BorrowRequest> getRequestsForStudent(String nomEtudiant, String classe) {
        return requestDao.findByStudent(nomEtudiant, classe);
    }

    @Override
    public void createRequest(String nomEtudiant, String classe, int bookId) {
        if (bookService.getBookById(bookId) == null || !bookService.getBookById(bookId).isDisponible()) {
            throw new IllegalArgumentException("Le livre n'est plus disponible.");
        }
        BorrowRequest request = new BorrowRequest();
        request.setNomEtudiant(nomEtudiant);
        request.setClasse(classe);
        request.setBookId(bookId);
        request.setStatut(EN_ATTENTE);
        requestDao.save(request);
    }

    @Override
    public void validateRequest(int requestId) {
        BorrowRequest request = requestDao.findById(requestId);
        if (request == null) {
            throw new IllegalArgumentException("Demande introuvable.");
        }
        requestDao.updateStatus(requestId, VALIDE);
        bookService.markUnavailable(request.getBookId());
    }
}
