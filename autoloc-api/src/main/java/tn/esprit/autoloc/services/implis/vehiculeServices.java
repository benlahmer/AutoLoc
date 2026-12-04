
package tn.esprit.autoloc.services.implis;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.Equipement;

import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IReservationRepository;

import tn.esprit.autoloc.services.IVehiculeServices;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class vehiculeServices implements IVehiculeServices {

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private final IReservationRepository reservationRepository;

    // Ajouter un véhicule
    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    // Récupérer tous les véhicules
    @Override
    public List<Vehicule> retrieveAllVehicules() {
        return vehiculeRepository.findAll();
    }

    // Récupérer un véhicule par ID
    @Override
    public Vehicule retrieveVehicule(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    // Modifier un véhicule
    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    // Supprimer un véhicule
    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    // Recherche par catégorie
    @Override
    public List<Vehicule> findByCategorie(
            CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    // Recherche par catégorie et tarif
    @Override
    public List<Vehicule> findByCategorieAndTarif(
            CategorieVehicule categorie,
            BigDecimal tarif) {

        return vehiculeRepository.findByCategorieAndTarifJournalier(
                categorie, tarif);
    }

    // Recherche par email client et catégorie
    @Override
    public List<Vehicule> findByClientEmailAndCategorie(
            String email,
            CategorieVehicule categorie) {

        return reservationRepository.findByClientEmailAndCategorie(
                email, categorie);
    }

    // Recherche par email client, catégorie et tarif
    @Override
    public List<Vehicule> findByClientEmailCategorieAndTarif(
            String email,
            CategorieVehicule categorie,
            BigDecimal tarif) {

        return reservationRepository
                .findByClientEmailCategorieAndTarif(
                        email, categorie, tarif);
    }

    // Affecter un équipement à un véhicule
    @Override
    @Transactional
    public void affecterEquipement(
            Long vehiculeId, Long equipementId) {

        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() ->
                        new RuntimeException("Véhicule introuvable"));

        Equipement equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() ->
                        new RuntimeException("Équipement introuvable"));

        if (vehicule.getEquipements().contains(equipement)) {
            throw new RuntimeException(
                    "Cet équipement est déjà affecté à ce véhicule");
        }

        vehicule.addEquipement(equipement);
    }

    // Désaffecter un équipement d'un véhicule
    @Override
    @Transactional
    public void desaffecterEquipement(
            Long vehiculeId, Long equipementId) {

        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() ->
                        new RuntimeException("Véhicule introuvable"));

        Equipement equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() ->
                        new RuntimeException("Équipement introuvable"));

        if (!vehicule.getEquipements().contains(equipement)) {
            throw new RuntimeException(
                    "Cet équipement n'est pas affecté à ce véhicule");
        }

        vehicule.removeEquipement(equipement);
    }
}
