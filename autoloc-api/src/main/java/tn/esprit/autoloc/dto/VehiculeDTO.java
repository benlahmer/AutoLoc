
package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class VehiculeDTO {

    private Long idVehicule;

    @NotBlank(message = "L'immatriculation est obligatoire !")
    private String immatriculation;

    @NotBlank(message = "La marque ne doit pas être vide !")
    private String marque;

    @NotBlank(message = "Le modèle ne doit pas être vide !")
    private String modele;

    private String categorie;

    @NotNull(message = "Le tarif est obligatoire !")
    @Positive(message = "Le tarif doit être positif !")
    private BigDecimal tarifJournalier;

    private String statut;

    private List<String> equipements;
}
