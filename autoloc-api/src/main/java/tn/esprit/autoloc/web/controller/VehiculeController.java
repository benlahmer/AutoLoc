
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.services.IVehiculeServices;

import java.util.List;

@Tag(name = "Vehiculeskhalil", description = "Gestion des véhicules")
@RestController
@RequiredArgsConstructor
@RequestMapping("Vehicules")
public class VehiculeController {

    private final IVehiculeServices idVehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @PostMapping("/Add")
    public VehiculeDTO createVehicule(@RequestBody Vehicule vehicule) {
        Vehicule saved = idVehiculeService.addVehicule(vehicule);
        return vehiculeMapper.toDTO(saved);
    }

    @GetMapping("/GetAll")
    public List<VehiculeDTO> getAllVehicules() {
        return idVehiculeService.retrieveAllVehicules()
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    @GetMapping("/Get/{id}")
    public VehiculeDTO getVehiculeById(@PathVariable Long id) {
        Vehicule vehicule = idVehiculeService.retrieveVehicule(id);
        return vehiculeMapper.toDTO(vehicule);
    }

    @PutMapping("/Update")
    public VehiculeDTO updateVehicule(@RequestBody Vehicule vehicule) {
        Vehicule updated = idVehiculeService.updateVehicule(vehicule);
        return vehiculeMapper.toDTO(updated);
    }

    @DeleteMapping("/Delete/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        idVehiculeService.deleteVehicule(id);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponse(responseCode = "200", description = "Équipement affecté avec succès")
    @PostMapping("/{id}/equipements/{equipementId}")
    public String affecterEquipement(
            @PathVariable Long id,
            @PathVariable Long equipementId) {

        idVehiculeService.affecterEquipement(id, equipementId);
        return "Équipement affecté au véhicule avec succès";
    }

    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @ApiResponse(responseCode = "200", description = "Équipement désaffecté avec succès")
    @DeleteMapping("/{id}/equipements/{equipementId}")
    public String desaffecterEquipement(
            @PathVariable Long id,
            @PathVariable Long equipementId) {

        idVehiculeService.desaffecterEquipement(id, equipementId);
        return "Équipement désaffecté du véhicule avec succès";
    }

    @Operation(
            summary = "Ajouter un véhicule avec ses équipements",
            description = "Crée un véhicule avec ses nouveaux équipements"
    )
    @ApiResponse(responseCode = "200", description = "Véhicule et équipements créés")
    @PostMapping("/AddWithEquipements")
    public VehiculeDTO addVehiculeWithEquipements(
            @RequestBody VehiculeDTO dto) {

        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        if (dto.getEquipements() != null) {
            for (String libelle : dto.getEquipements()) {
                Equipement equipement = new Equipement();
                equipement.setLibelle(libelle);
                vehicule.addEquipement(equipement);
            }
        }

        Vehicule saved = idVehiculeService.addVehicule(vehicule);
        return vehiculeMapper.toDTO(saved);
    }
}
