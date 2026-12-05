
package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface IReservationRepository
        extends JpaRepository<Reservation, Long> {

    // J1 : Recherche des véhicules par email du client et catégorie
    @EntityGraph(attributePaths = {"equipements"})
    @Query("""
        SELECT DISTINCT r.vehicule
        FROM Reservation r
        WHERE LOWER(r.client.email) = LOWER(:email)
        AND r.vehicule.categorie = :categorie
    """)
    List<Vehicule> findByClientEmailAndCategorie(
            @Param("email") String email,
            @Param("categorie") CategorieVehicule categorie
    );

    // J2 : Recherche par email, catégorie et tarif journalier
    @EntityGraph(attributePaths = {"equipements"})
    @Query("""
        SELECT DISTINCT r.vehicule
        FROM Reservation r
        WHERE LOWER(r.client.email) = LOWER(:email)
        AND r.vehicule.categorie = :categorie
        AND r.vehicule.tarifJournalier = :tarif
    """)
    List<Vehicule> findByClientEmailCategorieAndTarif(
            @Param("email") String email,
            @Param("categorie") CategorieVehicule categorie,
            @Param("tarif") BigDecimal tarif
    );
}
