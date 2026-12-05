
package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.Equipement;

import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.dto.VehiculeResumeDTO;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    // 1. ENTITY -> DTO DETAILLE

    @Mapping(target = "id", source = "idVehicule")
    @Mapping(target = "nomAgence", source = "agence.nom")
    @Mapping(target = "equipements", source = "equipements")
    VehiculeResponseDTO toDto(Vehicule vehicule);


    // 2. ENTITY -> DTO RESUME

    @Mapping(target = "id", source = "idVehicule")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);

    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);


    // 3. REQUEST DTO -> ENTITY

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO dto);


    // 4. ANCIEN DTO -> ENTITY

    @Mapping(target = "idVehicule", source = "idVehicule")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);


    // 5. ENTITY -> ANCIEN DTO

    @Mapping(target = "idVehicule", source = "idVehicule")
    VehiculeDTO toDTO(Vehicule vehicule);


    // 6. LIST<String> -> SET<Equipement>

    default Set<Equipement> map(List<String> equipements) {

        if (equipements == null) {
            return new HashSet<>();
        }

        return equipements.stream()
                .map(libelle -> {
                    Equipement equipement = new Equipement();
                    equipement.setLibelle(libelle);
                    return equipement;
                })
                .collect(Collectors.toSet());
    }


    // 7. SET<Equipement> -> LIST<String>

    default List<String> map(Set<Equipement> equipements) {

        if (equipements == null) {
            return new ArrayList<>();
        }

        return equipements.stream()
                .map(Equipement::getLibelle)
                .collect(Collectors.toList());
    }


    // 8. EQUIPEMENT -> LIBELLE

    default String toLibelle(Equipement equipement) {

        if (equipement == null) {
            return null;
        }

        return equipement.getLibelle();
    }
}
