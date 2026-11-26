
package tn.esprit.autoloc.services;

import tn.esprit.autoloc.domain.Vehicule;
import java.util.List;

public interface IVehiculeServices {

    Vehicule addVehicule(Vehicule vehicule);

    List<Vehicule> retrieveAllVehicules();

    Vehicule retrieveVehicule(Long id);

    Vehicule updateVehicule(Vehicule vehicule);

    void deleteVehicule(Long id);

    // Affectation et désaffectation des équipements
    void affecterEquipement(Long vehiculeId, Long equipementId);

    void desaffecterEquipement(Long vehiculeId, Long equipementId);
}
