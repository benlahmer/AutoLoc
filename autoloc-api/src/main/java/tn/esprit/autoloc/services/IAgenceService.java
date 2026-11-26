
package tn.esprit.autoloc.services;

import tn.esprit.autoloc.domain.Agence;
import java.util.List;

public interface  IAgenceService {

    // CRUD
    Agence create(Agence agence);

    Agence findById(Long id);

    List<Agence> findAll();

    Agence update(Long id, Agence agence);

    void deleteById(Long id);

    // Relation Agence - Employee
    void affecterEmploye(Long idAgence, Long idEmployee);

    void desaffecterEmploye(Long idAgence, Long idEmployee);
}
