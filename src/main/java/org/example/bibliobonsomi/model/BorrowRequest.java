package org.example.bibliobonsomi.model;

public class BorrowRequest {
    private int id;
    private String nomEtudiant;
    private String classe;
    private int bookId;
    private String bookTitre;
    private String statut;

    public BorrowRequest() {}

    public BorrowRequest(int id, String nomEtudiant, String classe, int bookId, String bookTitre, String statut) {
        this.id = id;
        this.nomEtudiant = nomEtudiant;
        this.classe = classe;
        this.bookId = bookId;
        this.bookTitre = bookTitre;
        this.statut = statut;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomEtudiant() { return nomEtudiant; }
    public void setNomEtudiant(String nomEtudiant) { this.nomEtudiant = nomEtudiant; }

    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getBookTitre() { return bookTitre; }
    public void setBookTitre(String bookTitre) { this.bookTitre = bookTitre; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}
