package fr.esgi.burger.dto;

import lombok.Value;

import java.time.LocalDateTime;

@Value
public class CommandeDto {
    Long id;
    LocalDateTime dateHeureCreation;
    String nomBurger;
    String nomAccompagnement;
    String nomBoisson;
}
