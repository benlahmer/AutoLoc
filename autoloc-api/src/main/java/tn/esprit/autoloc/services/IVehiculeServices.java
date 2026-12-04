
package tn.esprit.autoloc.services;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeServices {

    // Ajouter un véhicule
    Vehicule addVehicule(Vehicule vehicule);

    // Récupérer tous les véhicules
    List<Vehicule> retrieveAllVehicules();

    // Récupérer un véhicule par ID
    Vehicule retrieveVehicule(Long id);

    // Modifier un véhicule
    Vehicule updateVehicule(Vehicule vehicule);

    // Supprimer un véhicule
    void deleteVehicule(Long id);

    // Recherche par catégorie
    List<Vehicule> findByCategorie(
            CategorieVehicule categorie);

    // Recherche par catégorie et tarif
    List<Vehicule> findByCategorieAndTarif(
            CategorieVehicule categorie,
            BigDecimal tarif);

    // Recherche par email client et catégorie
    List<Vehicule> findByClientEmailAndCategorie(
            String email,
            CategorieVehicule categorie);

    // Recherche par email client, catégorie et tarif
    List<Vehicule> findByClientEmailCategorieAndTarif(
            String email,
            CategorieVehicule categorie,
            BigDecimal tarif);

    // Affecter un équipement
    void affecterEquipement(Long vehiculeId, Long equipementId);

    // Désaffecter un équipement
    void desaffecterEquipement(Long vehiculeId, Long equipementId);
}
