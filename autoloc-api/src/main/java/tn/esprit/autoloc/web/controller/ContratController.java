package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.services.IContratService;
import io.swagger.v3.oas.annotations.tags.Tag; // 👈 Import indispensable

import java.util.List;
@Tag(name = "Gestion des Contrats", description = "Opérations CRUD pour les contrats") // 👈 Ajout du Tag

@RestController
@RequiredArgsConstructor
@RequestMapping("/Contrats")
public class ContratController {

    // ⚠️ Vérifiez que cette ligne est bien là et que le champ est en "final"
    private final IContratService contratService;

    @PostMapping("/Add")
    public Contrat create(@RequestBody Contrat contrat) {
        return contratService.create(contrat);
    }

    @GetMapping("/GetAll")
    public List<Contrat> findAll() {
        return contratService.findAll();
    }

    @GetMapping("/Get/{id}")
    public Contrat findById(@PathVariable Long id) {
        return contratService.findById(id);
    }

    @PutMapping("/Update/{id}")
    public Contrat update(@PathVariable Long id, @RequestBody Contrat contrat) {
        return contratService.update(id, contrat);
    }

    @DeleteMapping("/Delete/{id}")
    public void delete(@PathVariable Long id) {
        contratService.deleteById(id);
    }
}