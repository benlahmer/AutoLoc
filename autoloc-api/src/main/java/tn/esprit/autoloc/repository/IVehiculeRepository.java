package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    @Override
    @EntityGraph(attributePaths = {"equipements"})
    List<Vehicule> findAll();
    @EntityGraph(attributePaths = {"equipements"})
    @Override
    Optional<Vehicule> findById(Long id);
}