package org.example.bibliobonsomi.controller;

import org.example.bibliobonsomi.service.BookService;
import org.example.bibliobonsomi.service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private BookService bookService;

    @Autowired
    private RequestService requestService;

    @GetMapping({"/", "/home"})
    public String home() {
        return "home";
    }

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", bookService.getAvailableBooks());
        return "books";
    }

    @GetMapping("/borrow")
    public String borrowForm(@RequestParam(value = "bookId", required = false) Integer bookId, Model model) {
        model.addAttribute("books", bookService.getAvailableBooks());
        model.addAttribute("selectedBookId", bookId);
        return "borrow";
    }

    @PostMapping("/borrow")
    public String submitBorrow(
            @RequestParam("nomEtudiant") String nomEtudiant,
            @RequestParam("classe") String classe,
            @RequestParam("bookId") int bookId,
            Model model
    ) {
        try {
            requestService.createRequest(nomEtudiant, classe, bookId);
            model.addAttribute("message", "Demande d’emprunt envoyée avec succès.");
            model.addAttribute("messageType", "ok");
        } catch (IllegalArgumentException e) {
            model.addAttribute("message", e.getMessage());
            model.addAttribute("messageType", "err");
        }
        model.addAttribute("books", bookService.getAvailableBooks());
        model.addAttribute("selectedBookId", bookId);
        return "borrow";
    }

    @GetMapping("/my-requests")
    public String myRequests(@RequestParam(value = "nomEtudiant", required = false) String nomEtudiant,
                             @RequestParam(value = "classe", required = false) String classe,
                             Model model) {
        if (nomEtudiant != null && !nomEtudiant.isBlank() && classe != null && !classe.isBlank()) {
            model.addAttribute("requests", requestService.getRequestsForStudent(nomEtudiant, classe));
            model.addAttribute("searchName", nomEtudiant);
            model.addAttribute("searchClass", classe);
        } else {
            model.addAttribute("requests", requestService.getAllRequests());
        }
        return "my-requests";
    }
}
