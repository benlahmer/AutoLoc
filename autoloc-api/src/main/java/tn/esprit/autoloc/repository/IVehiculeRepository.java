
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

    @Override
    @EntityGraph(attributePaths = {"equipements"})
    List<Vehicule> findAll();

    @Override
    @EntityGraph(attributePaths = {"equipements"})
    Optional<Vehicule> findById(Long id);

    // Recherche par catégorie
    List<Vehicule> findByCategorie(
            CategorieVehicule categorie);

    // Recherche par catégorie et tarif
    List<Vehicule> findByCategorieAndTarifJournalier(
            CategorieVehicule categorie,
            BigDecimal tarifJournalier);
}
