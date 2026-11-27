
package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.services.IContratService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@Tag(
        name = "Gestion des Contrats",
        description = "CRUD et gestion des paiements des contrats"
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/Contrats")
public class ContratController {

    private final IContratService contratService;

    // ================= CRUD =================

    @Operation(summary = "Ajouter un contrat")
    @ApiResponse(responseCode = "200", description = "Contrat créé")
    @PostMapping("/Add")
    public Contrat create(@RequestBody Contrat contrat) {
        return contratService.create(contrat);
    }

    @Operation(summary = "Afficher tous les contrats")
    @GetMapping("/GetAll")
    public List<Contrat> findAll() {
        return contratService.findAll();
    }

    @Operation(summary = "Afficher un contrat par ID")
    @GetMapping("/Get/{id}")
    public Contrat findById(@PathVariable Long id) {
        return contratService.findById(id);
    }

    @Operation(summary = "Modifier un contrat")
    @PutMapping("/Update/{id}")
    public Contrat update(
            @PathVariable Long id,
            @RequestBody Contrat contrat
    ) {
        return contratService.update(id, contrat);
    }

    @Operation(summary = "Supprimer un contrat et ses paiements")
    @ApiResponse(responseCode = "200", description = "Contrat supprimé")
    @DeleteMapping("/Delete/{id}")
    public void delete(@PathVariable Long id) {
        contratService.deleteById(id);
    }

    // ========== ATELIER 8 : GESTION DES PAIEMENTS ==========

    @Operation(summary = "Ajouter un paiement à un contrat")
    @ApiResponse(responseCode = "200", description = "Paiement ajouté")
    @PostMapping("/{id}/paiements")
    public String ajouterPaiement(
            @PathVariable Long id,
            @RequestBody Paiement paiement
    ) {
        contratService.ajouterPaiement(id, paiement);
        return "Paiement ajouté avec succès au contrat";
    }

    @Operation(summary = "Retirer un paiement d'un contrat")
    @ApiResponse(responseCode = "200", description = "Paiement supprimé")
    @DeleteMapping("/{id}/paiements/{paiementId}")
    public String retirerPaiement(
            @PathVariable Long id,
            @PathVariable Long paiementId
    ) {
        contratService.retirerPaiement(id, paiementId);
        return "Paiement retiré du contrat avec succès";
    }
}
