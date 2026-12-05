package tn.esprit.autoloc.dto;

public record VehiculeResumeDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele
) {}