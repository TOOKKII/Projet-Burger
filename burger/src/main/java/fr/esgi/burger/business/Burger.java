package fr.esgi.burger.business;

import lombok.*;

public class Burger {

    private Long id;

    private String nom;

    private static Long compteur = 0L;

    public Burger(String nom) {
        id = ++compteur;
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
}
