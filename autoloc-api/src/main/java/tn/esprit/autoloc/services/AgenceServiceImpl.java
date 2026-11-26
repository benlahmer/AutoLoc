
package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employee;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeeRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;
    private final IEmployeeRepository employeeRepository;

    // ================= CRUD =================

    @Override
    public Agence create(Agence agence) {
        if (agence.getIdAgence() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle agence ne doit pas avoir d'identifiant");
        }
        return agenceRepository.save(agence);
    }

    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    @Override
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence update(Long id, Agence agence) {
        Agence existante = findById(id);

        existante.setNom(agence.getNom());
        existante.setVille(agence.getVille());
        existante.setAdresse(agence.getAdresse());
        existante.setTelephone(agence.getTelephone());

        return agenceRepository.save(existante);
    }

    @Override
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        agenceRepository.deleteById(id);
    }

    // ================= AFFECTER EMPLOYEE =================

    @Override
    @Transactional
    public void affecterEmploye(Long idAgence, Long idEmployee) {

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Agence", idAgence));

        Employee employee = employeeRepository.findById(idEmployee)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee", idEmployee));

        if (employee.getAgence() != null
                && employee.getAgence().getIdAgence().equals(idAgence)) {
            throw new IllegalArgumentException(
                    "Cet employé est déjà affecté à cette agence.");
        }

        // Retirer l'employé de son ancienne agence si nécessaire
        Agence ancienneAgence = employee.getAgence();

        if (ancienneAgence != null
                && ancienneAgence.getEmployees() != null) {
            ancienneAgence.getEmployees().removeIf(
                    e -> e.getIdEmployee().equals(idEmployee));
        }

        // Initialiser la liste si elle est null
        if (agence.getEmployees() == null) {
            agence.setEmployees(new ArrayList<>());
        }

        // Ajouter l'employé à la nouvelle agence
        if (!agence.getEmployees().contains(employee)) {
            agence.getEmployees().add(employee);
        }

        // Mettre à jour le côté propriétaire de la relation
        employee.setAgence(agence);

        employeeRepository.save(employee);
    }

    // ================= DESAFFECTER EMPLOYEE =================

    @Override
    @Transactional
    public void desaffecterEmploye(Long idAgence, Long idEmployee) {

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Agence", idAgence));

        Employee employee = employeeRepository.findById(idEmployee)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee", idEmployee));

        if (employee.getAgence() == null
                || !employee.getAgence().getIdAgence().equals(idAgence)) {
            throw new IllegalArgumentException(
                    "Cet employé n'appartient pas à cette agence.");
        }

        // Retirer l'employé de la liste de l'agence
        if (agence.getEmployees() != null) {
            agence.getEmployees().removeIf(
                    e -> e.getIdEmployee().equals(idEmployee));
        }

        // Mettre à null la clé étrangère agence_id_agence
        employee.setAgence(null);

        employeeRepository.save(employee);
    }
}
