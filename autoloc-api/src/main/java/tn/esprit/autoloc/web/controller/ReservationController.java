
package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.services.IContratService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Tag(
        name = "Gestion des Réservations",
        description = "CRUD des réservations et création des contrats"
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/Reservations")
public class ReservationController {

    private final IReservationRepository reservationRepository;
    private final IContratService contratService;

    // ================= CRUD =================

    @Operation(summary = "Ajouter une réservation")
    @PostMapping("/Add")
    public Reservation ajouterReservation(
            @RequestBody Reservation reservation
    ) {
        return reservationRepository.save(reservation);
    }

    @Operation(summary = "Afficher toutes les réservations")
    @GetMapping("/GetAll")
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Operation(summary = "Afficher une réservation par ID")
    @GetMapping("/Get/{id}")
    public Reservation getReservation(@PathVariable Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Réservation introuvable")
                );
    }

    // ========== ATELIER 8 : RESERVATION - CONTRAT ==========

    @Operation(
            summary = "Créer un contrat pour une réservation",
            description = "Crée un contrat associé à une réservation. " +
                    "Les paiements fournis sont enregistrés en cascade."
    )
    @ApiResponse(responseCode = "200", description = "Contrat créé avec succès")
    @ApiResponse(responseCode = "400", description = "Réservation possédant déjà un contrat")
    @PostMapping("/{id}/contrat")
    public Contrat creerContrat(
            @PathVariable Long id,
            @RequestBody Contrat contrat
    ) {
        return contratService.creerContrat(id, contrat);
    }
}
