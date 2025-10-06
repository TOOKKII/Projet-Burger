package fr.esgi.burger.business;

import lombok.Data;

public class Accompagnement {

    private Long id;

    private String nom;

    private static Long compteur = 0L;

    public Accompagnement() {
        id = ++compteur;
    }

    public Accompagnement(String nom) {
        this();
        this.nom = nom;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "Accompagnement{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                '}';
    }
}
