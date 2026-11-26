
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.services.IAgenceService;

import java.util.List;

@Tag(
        name = "Agence des vehicules",
        description = "Gestion des agences et des employés"
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/Agences")
public class AgenceController {

    private final IAgenceService agenceService;

    // ================= CRUD =================

    @PostMapping("/Add")
    public Agence create(@RequestBody Agence agence) {
        return agenceService.create(agence);
    }

    @GetMapping("/GetAll")
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @GetMapping("/Get/{id}")
    public Agence findById(@PathVariable Long id) {
        return agenceService.findById(id);
    }

    @PutMapping("/Update/{id}")
    public Agence update(
            @PathVariable Long id,
            @RequestBody Agence agence) {
        return agenceService.update(id, agence);
    }

    @DeleteMapping("/Delete/{id}")
    public void delete(@PathVariable Long id) {
        agenceService.deleteById(id);
    }

    // ================= RELATION AGENCE - EMPLOYEE =================

    @Operation(summary = "Affecter un employé à une agence")
    @PutMapping("/{idAgence}/employees/{idEmployee}")
    public String affecterEmploye(
            @PathVariable Long idAgence,
            @PathVariable Long idEmployee) {

        agenceService.affecterEmploye(idAgence, idEmployee);

        return "Employé affecté avec succès à l'agence.";
    }

    @Operation(summary = "Désaffecter un employé d'une agence")
    @DeleteMapping("/{idAgence}/employees/{idEmployee}")
    public String desaffecterEmploye(
            @PathVariable Long idAgence,
            @PathVariable Long idEmployee) {

        agenceService.desaffecterEmploye(idAgence, idEmployee);

        return "Employé désaffecté avec succès de l'agence.";
    }
}
