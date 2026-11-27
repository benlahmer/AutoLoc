
package tn.esprit.autoloc.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "contrat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;

    @Column(nullable = false)
    private LocalDate dateSignature;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal montantTotal;

    @Column(nullable = false)
    private Boolean valide;

    // Un contrat possède plusieurs paiements
    @OneToMany(
            mappedBy = "contrat",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<Paiement> paiements = new ArrayList<>();

    // Un contrat appartient à une agence
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agence_id_agence")
    private Agence agence;

    // Un contrat est associé à une seule réservation
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "reservation_id_reservation",
            unique = true
    )
    private Reservation reservation;

    // Synchroniser la relation OneToOne
    public void setReservation(Reservation reservation) {

        if (this.reservation == reservation) {
            return;
        }

        Reservation ancienneReservation = this.reservation;
        this.reservation = reservation;

        if (ancienneReservation != null
                && ancienneReservation.getContrat() == this) {
            ancienneReservation.setContrat(null);
        }

        if (reservation != null
                && reservation.getContrat() != this) {
            reservation.setContrat(this);
        }
    }

    // Ajouter un paiement
    public void addPaiement(Paiement paiement) {

        if (paiement == null) {
            throw new IllegalArgumentException(
                    "Le paiement ne peut pas être null."
            );
        }

        if (paiements == null) {
            paiements = new ArrayList<>();
        }

        if (paiements.contains(paiement)) {
            throw new IllegalStateException(
                    "Ce paiement existe déjà dans le contrat."
            );
        }

        if (paiement.getContrat() != null
                && paiement.getContrat() != this) {
            throw new IllegalStateException(
                    "Ce paiement appartient déjà à un autre contrat."
            );
        }

        paiements.add(paiement);
        paiement.setContrat(this);
    }

    // Retirer un paiement
    public void removePaiement(Paiement paiement) {

        if (paiement == null || paiements == null
                || !paiements.contains(paiement)) {
            throw new IllegalStateException(
                    "Ce paiement n'appartient pas à ce contrat."
            );
        }

        paiements.remove(paiement);
        paiement.setContrat(null);
    }
}
