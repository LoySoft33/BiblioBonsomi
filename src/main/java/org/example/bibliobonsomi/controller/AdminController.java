package org.example.bibliobonsomi.controller;

import jakarta.servlet.http.HttpSession;
import org.example.bibliobonsomi.service.BookService;
import org.example.bibliobonsomi.service.RequestService;
import org.example.bibliobonsomi.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private static final String SESSION_ADMIN = "ADMIN_CONNECTED";

    @Autowired
    private AdminService adminService;

    @Autowired
    private BookService bookService;

    @Autowired
    private RequestService requestService;

    @GetMapping("/login")
    public String loginForm() {
        return "admin/login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam("id") String id,
            @RequestParam("password") String password,
            HttpSession session,
            Model model
    ) {
        if (adminService.login(id, password)) {
            session.setAttribute(SESSION_ADMIN, true);
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("error", "Identifiants invalides.");
        return "admin/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (!isAdminLogged(session)) {
            return "redirect:/admin/login";
        }
        model.addAttribute("booksCount", bookService.getAllBooks().size());
        model.addAttribute("availableCount", bookService.getAvailableBooks().size());
        model.addAttribute("requestsCount", requestService.getAllRequests().size());
        return "admin/dashboard";
    }

    @GetMapping("/books")
    public String books(HttpSession session, Model model) {
        if (!isAdminLogged(session)) {
            return "redirect:/admin/login";
        }
        model.addAttribute("books", bookService.getAllBooks());
        return "admin/books";
    }

    @PostMapping("/books")
    public String addBook(HttpSession session, @RequestParam("titre") String titre) {
        if (!isAdminLogged(session)) {
            return "redirect:/admin/login";
        }
        if (titre != null && !titre.isBlank()) {
            bookService.addBook(titre.trim());
        }
        return "redirect:/admin/books";
    }

    @GetMapping("/requests")
    public String requests(HttpSession session, Model model) {
        if (!isAdminLogged(session)) {
            return "redirect:/admin/login";
        }
        model.addAttribute("requests", requestService.getAllRequests());
        return "admin/requests";
    }

    @PostMapping("/requests/{id}/validate")
    @Transactional
    public String validateRequest(HttpSession session, @PathVariable("id") int id) {
        if (!isAdminLogged(session)) {
            return "redirect:/admin/login";
        }
        requestService.validateRequest(id);
        return "redirect:/admin/requests";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }

    private boolean isAdminLogged(HttpSession session) {
        Object logged = session.getAttribute(SESSION_ADMIN);
        return logged != null && Boolean.TRUE.equals(logged);
    }
}
