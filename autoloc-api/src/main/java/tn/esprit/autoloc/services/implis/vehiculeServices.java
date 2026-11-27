
package tn.esprit.autoloc.services.implis;

import jakarta.persistence.ManyToOne;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.services.IVehiculeServices;

import java.util.List;

@Service
@RequiredArgsConstructor
public class vehiculeServices implements IVehiculeServices {

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> retrieveAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule retrieveVehicule(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    // Affecter un équipement à un véhicule
    @Override
    @Transactional
    public void affecterEquipement(Long vehiculeId, Long equipementId) {

        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable"));

        Equipement equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable"));

        if (vehicule.getEquipements().contains(equipement)) {
            throw new RuntimeException("Cet équipement est déjà affecté à ce véhicule");
        }

        vehicule.addEquipement(equipement);
    }

    // Désaffecter un équipement d'un véhicule
    @Override
    @Transactional
    public void desaffecterEquipement(Long vehiculeId, Long equipementId) {

        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable"));

        Equipement equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable"));

        if (!vehicule.getEquipements().contains(equipement)) {
            throw new RuntimeException("Cet équipement n'est pas affecté à ce véhicule");
        }

        vehicule.removeEquipement(equipement);
    }
}
