
package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.OneToMany;
import tn.esprit.autoloc.domain.Reservation;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "vehicule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;

    @Column(nullable = false, unique = true, length = 20)
    private String immatriculation;

    @Column(nullable = false, length = 50)
    private String marque;

    @Column(nullable = false, length = 50)
    private String modele;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CategorieVehicule categorie;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal tarifJournalier;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutVehicule statut;

    @ManyToMany(
            fetch = FetchType.LAZY,
            cascade = CascadeType.PERSIST
    )
    @JoinTable(
            name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "vehicule_id_vehicule"),
            inverseJoinColumns = @JoinColumn(name = "equipement_id_equipement")
    )
    private Set<Equipement> equipements = new HashSet<>();
    // Relation ManyToOne avec Agence
    @JsonBackReference("agence-vehicules")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agence_id_agence")
    private Agence agence;

    // Relation OneToMany avec Maintenance
    @JsonIgnore
    @OneToMany(
            mappedBy = "vehicule",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    private List<Maintenance> maintenances = new ArrayList<>();

    // Ajouter un équipement : synchroniser les deux côtés
    public void addEquipement(Equipement equipement) {
        if (equipement != null) {
            this.equipements.add(equipement);
            equipement.getVehicules().add(this);
        }
    }

    // Retirer un équipement : synchroniser les deux côtés
    public void removeEquipement(Equipement equipement) {
        if (equipement != null) {
            this.equipements.remove(equipement);
            equipement.getVehicules().remove(this);
        }
    }
    @OneToMany(mappedBy = "vehicule", cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();
}
