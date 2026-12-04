
package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "reservation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    @Column(nullable = false)
    private LocalDate dateDebut;

    @Column(nullable = false)
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutReservation statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicule_id_vehicule")
    private Vehicule vehicule;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id_client")
    private Client client;

    // Côté inverse de la relation OneToOne
    @OneToOne(mappedBy = "reservation", fetch = FetchType.LAZY)
    @JsonIgnore
    private Contrat contrat;

    // Synchroniser la relation avec Contrat
    public void setContrat(Contrat contrat) {
        if (this.contrat == contrat) {
            return;
        }

        Contrat ancienContrat = this.contrat;
        this.contrat = contrat;

        if (ancienContrat != null
                && ancienContrat.getReservation() == this) {
            ancienContrat.setReservation(null);
        }

        if (contrat != null && contrat.getReservation() != this) {
            contrat.setReservation(this);
        }
    }


}
