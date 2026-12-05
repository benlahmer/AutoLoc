
package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    // Récupérer tous les véhicules avec leurs équipements
    @Override
    @EntityGraph(attributePaths = {"equipements"})
    List<Vehicule> findAll();

    // Récupérer un véhicule par ID avec ses équipements
    @Override
    @EntityGraph(attributePaths = {"equipements"})
    Optional<Vehicule> findById(Long id);

    // Recherche par catégorie
    @EntityGraph(attributePaths = {"equipements"})
    List<Vehicule> findByCategorie(
            CategorieVehicule categorie
    );

    // Recherche par catégorie et tarif journalier
    @EntityGraph(attributePaths = {"equipements"})
    List<Vehicule> findByCategorieAndTarifJournalier(
            CategorieVehicule categorie,
            BigDecimal tarifJournalier
    );
}
