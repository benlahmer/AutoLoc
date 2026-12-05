
package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;

import tn.esprit.autoloc.dto.VehiculeDTO;

import tn.esprit.autoloc.web.mapper.VehiculeMapper;
import tn.esprit.autoloc.services.IVehiculeServices;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Vehiculeskhalil", description = "Gestion des véhicules")
@RestController
@RequiredArgsConstructor
@RequestMapping("/Vehicules")
public class VehiculeController {

    private final IVehiculeServices idVehiculeService;
    private final VehiculeMapper vehiculeMapper;

    // Ajouter un véhicule
    @Operation(summary = "Ajouter un véhicule")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @PostMapping("/Add")
    public ResponseEntity<VehiculeDTO> createVehicule(
            @Valid @RequestBody VehiculeDTO dto) {

        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        Vehicule saved = idVehiculeService.addVehicule(vehicule);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(vehiculeMapper.toDTO(saved));
    }

    // Récupérer tous les véhicules
    @Operation(summary = "Récupérer tous les véhicules")
    @GetMapping("/GetAll")
    public ResponseEntity<List<VehiculeDTO>> getAllVehicules() {

        List<VehiculeDTO> vehicules =
                idVehiculeService.retrieveAllVehicules()
                        .stream()
                        .map(vehiculeMapper::toDTO)
                        .toList();

        return ResponseEntity.ok(vehicules);
    }

    // Récupérer un véhicule par ID
    @Operation(summary = "Récupérer un véhicule par ID")
    @GetMapping("/Get/{id}")
    public ResponseEntity<VehiculeDTO> getVehiculeById(
            @PathVariable Long id) {

        Vehicule vehicule = idVehiculeService.retrieveVehicule(id);

        if (vehicule == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(vehiculeMapper.toDTO(vehicule));
    }

    // Recherche par catégorie
    @Operation(summary = "Rechercher les véhicules par catégorie")
    @ApiResponse(responseCode = "200",
            description = "Liste des véhicules trouvés")
    @GetMapping("/GetByCategorie/{categorie}")
    public ResponseEntity<List<VehiculeDTO>> getVehiculesByCategorie(
            @PathVariable CategorieVehicule categorie) {

        List<VehiculeDTO> vehicules =
                idVehiculeService.findByCategorie(categorie)
                        .stream()
                        .map(vehiculeMapper::toDTO)
                        .toList();

        return ResponseEntity.ok(vehicules);
    }

    // Recherche par catégorie et tarif
    @Operation(summary = "Rechercher les véhicules par catégorie et tarif")
    @GetMapping("/GetByCategorieAndTarif/{categorie}/{tarif}")
    public ResponseEntity<List<VehiculeDTO>> getVehiculesByCategorieAndTarif(
            @PathVariable CategorieVehicule categorie,
            @PathVariable BigDecimal tarif) {

        List<VehiculeDTO> vehicules =
                idVehiculeService.findByCategorieAndTarif(categorie, tarif)
                        .stream()
                        .map(vehiculeMapper::toDTO)
                        .toList();

        return ResponseEntity.ok(vehicules);
    }

    // Recherche par email client et catégorie
    @Operation(summary = "Rechercher par email client et catégorie")
    @GetMapping("/GetByClientEmailAndCategorie")
    public ResponseEntity<List<VehiculeDTO>> getByClientEmailAndCategorie(
            @RequestParam String email,
            @RequestParam CategorieVehicule categorie) {

        List<VehiculeDTO> vehicules =
                idVehiculeService.findByClientEmailAndCategorie(
                                email, categorie)
                        .stream()
                        .map(vehiculeMapper::toDTO)
                        .toList();

        return ResponseEntity.ok(vehicules);
    }

    // Recherche par email client, catégorie et tarif
    @Operation(summary = "Rechercher par email, catégorie et tarif")
    @GetMapping("/GetByClientEmailCategorieAndTarif")
    public ResponseEntity<List<VehiculeDTO>>
    getByClientEmailCategorieAndTarif(
            @RequestParam String email,
            @RequestParam CategorieVehicule categorie,
            @RequestParam BigDecimal tarif) {

        List<VehiculeDTO> vehicules =
                idVehiculeService.findByClientEmailCategorieAndTarif(
                                email, categorie, tarif)
                        .stream()
                        .map(vehiculeMapper::toDTO)
                        .toList();

        return ResponseEntity.ok(vehicules);
    }

    // Modifier un véhicule
    @Operation(summary = "Modifier un véhicule")
    @PutMapping("/Update")
    public ResponseEntity<VehiculeDTO> updateVehicule(
            @Valid @RequestBody VehiculeDTO dto) {

        if (dto.getIdVehicule() == null) {
            return ResponseEntity.badRequest().build();
        }

        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        Vehicule updated = idVehiculeService.updateVehicule(vehicule);

        return ResponseEntity.ok(vehiculeMapper.toDTO(updated));
    }

    // Supprimer un véhicule
    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("/Delete/{id}")
    public ResponseEntity<Void> deleteVehicule(
            @PathVariable Long id) {

        idVehiculeService.deleteVehicule(id);

        return ResponseEntity.noContent().build();
    }

    // Affecter un équipement
    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponse(responseCode = "200",
            description = "Équipement affecté avec succès")
    @PostMapping("/{id}/equipements/{equipementId}")
    public ResponseEntity<String> affecterEquipement(
            @PathVariable Long id,
            @PathVariable Long equipementId) {

        idVehiculeService.affecterEquipement(id, equipementId);

        return ResponseEntity.ok(
                "Équipement affecté au véhicule avec succès");
    }

    // Désaffecter un équipement
    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @DeleteMapping("/{id}/equipements/{equipementId}")
    public ResponseEntity<String> desaffecterEquipement(
            @PathVariable Long id,
            @PathVariable Long equipementId) {

        idVehiculeService.desaffecterEquipement(id, equipementId);

        return ResponseEntity.ok(
                "Équipement désaffecté du véhicule avec succès");
    }

    // Ajouter un véhicule avec ses équipements
    @Operation(
            summary = "Ajouter un véhicule avec ses équipements",
            description = "Crée un véhicule avec ses nouveaux équipements"
    )
    @ApiResponse(responseCode = "201",
            description = "Véhicule et équipements créés")
    @PostMapping("/AddWithEquipements")
    public ResponseEntity<VehiculeDTO> addVehiculeWithEquipements(
            @Valid @RequestBody VehiculeDTO dto) {

        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        if (dto.getEquipements() != null) {

            for (String libelle : dto.getEquipements()) {

                Equipement equipement = new Equipement();
                equipement.setLibelle(libelle);

                vehicule.addEquipement(equipement);
            }
        }

        Vehicule saved = idVehiculeService.addVehicule(vehicule);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(vehiculeMapper.toDTO(saved));
    }
}
