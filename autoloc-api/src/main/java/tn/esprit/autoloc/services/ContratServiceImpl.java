
package tn.esprit.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;

import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IReservationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;

    // ================= CRUD =================

    @Override
    @Transactional
    public Contrat create(Contrat contrat) {
        if (contrat.getIdContrat() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau contrat ne doit pas avoir d'identifiant"
            );
        }

        return contratRepository.save(contrat);
    }

    @Override
    @Transactional(readOnly = true)
    public Contrat findById(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contrat", id)
                );
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contrat> findAll() {
        return contratRepository.findAll();
    }

    @Override
    @Transactional
    public Contrat update(Long id, Contrat contrat) {

        Contrat existant = contratRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contrat", id)
                );

        existant.setDateSignature(contrat.getDateSignature());
        existant.setMontantTotal(contrat.getMontantTotal());
        existant.setValide(contrat.getValide());
        existant.setAgence(contrat.getAgence());

        return contratRepository.save(existant);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {

        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contrat", id)
                );

        contratRepository.delete(contrat);
    }

    // ========== ATELIER 8 : RESERVATION - CONTRAT ==========

    @Override
    @Transactional
    public Contrat creerContrat(Long reservationId, Contrat contrat) {

        if (contrat == null) {
            throw new IllegalArgumentException(
                    "Le contrat ne peut pas être null"
            );
        }

        if (contrat.getIdContrat() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau contrat ne doit pas avoir d'identifiant"
            );
        }

        Reservation reservation = reservationRepository
                .findById(reservationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Reservation", reservationId)
                );

        // Refuser un deuxième contrat pour la même réservation
        if (contratRepository.existsByReservation_IdReservation(reservationId)) {
            throw new IllegalStateException(
                    "Cette réservation possède déjà un contrat"
            );
        }

        // Synchroniser les deux côtés de la relation
        contrat.setReservation(reservation);

        // Synchroniser le côté Paiement de chaque paiement reçu
        if (contrat.getPaiements() != null) {
            for (Paiement paiement : contrat.getPaiements()) {

                if (paiement.getIdPaiement() != null) {
                    throw new IllegalArgumentException(
                            "Les nouveaux paiements ne doivent pas avoir d'identifiant"
                    );
                }

                if (paiement.getContrat() != null
                        && paiement.getContrat() != contrat) {
                    throw new IllegalStateException(
                            "Un paiement appartient déjà à un autre contrat"
                    );
                }

                paiement.setContrat(contrat);
            }
        }

        // CascadeType.ALL enregistre également les paiements
        return contratRepository.save(contrat);
    }

    // ========== ATELIER 8 : AJOUTER UN PAIEMENT ==========

    @Override
    @Transactional
    public void ajouterPaiement(Long contratId, Paiement paiement) {

        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contrat", contratId)
                );

        if (paiement == null) {
            throw new IllegalArgumentException(
                    "Le paiement ne peut pas être null"
            );
        }

        if (paiement.getIdPaiement() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau paiement ne doit pas avoir d'identifiant"
            );
        }

        // Synchronisation des deux côtés par la méthode de l'entité
        contrat.addPaiement(paiement);
    }

    // ========== ATELIER 8 : RETIRER UN PAIEMENT ==========

    @Override
    @Transactional
    public void retirerPaiement(Long contratId, Long paiementId) {

        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Contrat", contratId)
                );

        Paiement paiement = contrat.getPaiements()
                .stream()
                .filter(p -> p.getIdPaiement().equals(paiementId))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Paiement", paiementId)
                );

        // orphanRemoval = true supprimera le paiement de la base
        contrat.removePaiement(paiement);
    }
}
