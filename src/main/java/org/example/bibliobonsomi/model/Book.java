package org.example.bibliobonsomi.model;

public class Book {
    private int id;
    private String titre;
    private boolean disponible;

    public Book() {}

    public Book(int id, String titre, boolean disponible) {
        this.id = id;
        this.titre = titre;
        this.disponible = disponible;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
