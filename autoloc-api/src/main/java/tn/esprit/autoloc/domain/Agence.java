package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agence")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence;


    private String nom;
    private String ville;
    private String adresse;
    private String telephone;
    @OneToMany(mappedBy = "agence", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Vehicule> vehicules = new ArrayList<>();

    @OneToMany(mappedBy = "agence", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Employee> employees = new ArrayList<>();

    // Affecter un employé à cette agence
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("L'employé ne peut pas être null.");
        }

        if (employees == null) {
            employees = new ArrayList<>();
        }

        if (employee.getAgence() == this) {
            if (!employees.contains(employee)) {
                employees.add(employee);
            }
            return;
        }

        // Retirer l'employé de son ancienne agence, s'il en possède une
        Agence ancienneAgence = employee.getAgence();

        if (ancienneAgence != null) {
            if (ancienneAgence.getEmployees() != null) {
                ancienneAgence.getEmployees().remove(employee);
            }
        }

        employees.add(employee);
        employee.setAgence(this);
    }

    // Désaffecter un employé de cette agence
    public void removeEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("L'employé ne peut pas être null.");
        }

        if (employee.getAgence() != this || employees == null
                || !employees.contains(employee)) {
            throw new IllegalStateException(
                    "Cet employé n'est pas affecté à cette agence."
            );
        }

        employees.remove(employee);
        employee.setAgence(null);
    }

    // Affecter un véhicule à cette agence
    public void addVehicule(Vehicule vehicule) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le véhicule ne peut pas être null.");
        }

        if (vehicules == null) {
            vehicules = new ArrayList<>();
        }

        if (vehicule.getAgence() == this) {
            if (!vehicules.contains(vehicule)) {
                vehicules.add(vehicule);
            }
            return;
        }

        Agence ancienneAgence = vehicule.getAgence();

        if (ancienneAgence != null && ancienneAgence.getVehicules() != null) {
            ancienneAgence.getVehicules().remove(vehicule);
        }

        vehicules.add(vehicule);
        vehicule.setAgence(this);
    }

    // Retirer un véhicule de cette agence
    public void removeVehicule(Vehicule vehicule) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le véhicule ne peut pas être null.");
        }

        if (vehicule.getAgence() != this || vehicules == null
                || !vehicules.contains(vehicule)) {
            throw new IllegalStateException(
                    "Ce véhicule n'est pas affecté à cette agence."
            );
        }

        vehicules.remove(vehicule);
        vehicule.setAgence(null);
    }

}