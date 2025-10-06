package fr.esgi.burger.business;

import lombok.*;

public class Boisson {

    private Long id;

    @NonNull
    private String nom;

    private static Long compteur = 0L;

    public Boisson(String nom) {
        id = ++compteur;
        this.nom = nom;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NonNull String getNom() {
        return nom;
    }

    public void setNom(@NonNull String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "Boisson{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                '}';
    }
}
