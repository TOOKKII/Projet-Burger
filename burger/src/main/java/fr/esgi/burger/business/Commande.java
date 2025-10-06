package fr.esgi.burger.business;

import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Builder
public class Commande {

	private Long id;
	private LocalDateTime dateHeureCreation;
	private boolean estSurPlace;
	private Burger burger;
	private Accompagnement accompagnement;
	private Boisson boisson;
	private String remarques;
	private List<String> sauces;
	private static Long compteur = 0L;

	// Default constructor
	// constructeur par défaut
	public Commande() {
		id = ++compteur;
		dateHeureCreation = LocalDateTime.now();
		sauces = new ArrayList<>();
	}

	public static Long consumeCompteur() {
		return ++compteur;
	}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDateHeureCreation() {
        return dateHeureCreation;
    }

    public void setDateHeureCreation(LocalDateTime dateHeureCreation) {
        this.dateHeureCreation = dateHeureCreation;
    }

    public boolean isEstSurPlace() {
        return estSurPlace;
    }

    public void setEstSurPlace(boolean estSurPlace) {
        this.estSurPlace = estSurPlace;
    }

    public Burger getBurger() {
        return burger;
    }

    public void setBurger(Burger burger) {
        this.burger = burger;
    }

    public Accompagnement getAccompagnement() {
        return accompagnement;
    }

    public void setAccompagnement(Accompagnement accompagnement) {
        this.accompagnement = accompagnement;
    }

    public Boisson getBoisson() {
        return boisson;
    }

    public void setBoisson(Boisson boisson) {
        this.boisson = boisson;
    }

    public String getRemarques() {
        return remarques;
    }

    public void setRemarques(String remarques) {
        this.remarques = remarques;
    }

    public List<String> getSauces() {
        return sauces;
    }

    public void setSauces(List<String> sauces) {
        this.sauces = sauces;
    }
}