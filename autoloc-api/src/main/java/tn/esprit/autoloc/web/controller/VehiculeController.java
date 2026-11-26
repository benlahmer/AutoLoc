
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.services.IVehiculeServices;

import java.util.List;

@Tag(name = "Vehiculeskhalil", description = "Gestion des véhicules")
@RestController
@RequiredArgsConstructor
@RequestMapping("Vehicules")
public class VehiculeController {

    private final IVehiculeServices idVehiculeService;

    @PostMapping("/Add")
    public Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return idVehiculeService.addVehicule(vehicule);
    }

    @GetMapping("/GetAll")
    public List<Vehicule> getAllVehicules() {
        return idVehiculeService.retrieveAllVehicules();
    }

    @GetMapping("/Get/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return idVehiculeService.retrieveVehicule(id);
    }

    @PutMapping("/Update")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return idVehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/Delete/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        idVehiculeService.deleteVehicule(id);
    }

    // Affecter un équipement à un véhicule
    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponse(responseCode = "200", description = "Équipement affecté avec succès")
    @PostMapping("/{id}/equipements/{equipementId}")
    public String affecterEquipement(
            @PathVariable Long id,
            @PathVariable Long equipementId) {

        idVehiculeService.affecterEquipement(id, equipementId);
        return "Équipement affecté au véhicule avec succès";
    }

    // Désaffecter un équipement d'un véhicule
    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @ApiResponse(responseCode = "200", description = "Équipement désaffecté avec succès")
    @DeleteMapping("/{id}/equipements/{equipementId}")
    public String desaffecterEquipement(
            @PathVariable Long id,
            @PathVariable Long equipementId) {

        idVehiculeService.desaffecterEquipement(id, equipementId);
        return "Équipement désaffecté du véhicule avec succès";
    }
}
