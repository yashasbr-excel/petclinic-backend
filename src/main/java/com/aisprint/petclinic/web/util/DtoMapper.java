package com.aisprint.petclinic.web.util;

import com.aisprint.petclinic.model.*;
import com.aisprint.petclinic.web.dto.*;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Maps entities to BFF DTOs. Used by REST controllers.
 */
public final class DtoMapper {

    private DtoMapper() {
    }

    public static OwnerDto toOwnerDto(Owner owner) {
        if (owner == null) return null;
        List<PetDto> pets = owner.getPets() == null ? List.of() : owner.getPets().stream().map(DtoMapper::toPetDto).collect(Collectors.toList());
        return new OwnerDto(
                owner.getId(),
                owner.getFirstName(),
                owner.getLastName(),
                owner.getAddress(),
                owner.getCity(),
                owner.getTelephone(),
                pets
        );
    }

    public static PetDto toPetDto(Pet pet) {
        if (pet == null) return null;
        PetTypeDto type = pet.getType() == null ? null : toPetTypeDto(pet.getType());
        Integer ownerId = pet.getOwner() == null ? null : pet.getOwner().getId();
        List<VisitDto> visits = pet.getVisits() == null ? List.of() : pet.getVisits().stream().map(DtoMapper::toVisitDto).collect(Collectors.toList());
        return new PetDto(
                pet.getId(),
                pet.getName(),
                pet.getBirthDate(),
                type,
                ownerId,
                visits
        );
    }

    public static VisitDto toVisitDto(Visit visit) {
        if (visit == null) return null;
        Integer petId = visit.getPet() == null ? null : visit.getPet().getId();
        return new VisitDto(visit.getId(), visit.getDate(), visit.getDescription(), petId);
    }

    public static PetTypeDto toPetTypeDto(PetType pt) {
        if (pt == null) return null;
        return new PetTypeDto(pt.getId(), pt.getName());
    }

    public static VetDto toVetDto(Vet vet) {
        if (vet == null) return null;
        List<SpecialtyDto> specs = vet.getSpecialties() == null ? Collections.emptyList() : vet.getSpecialties().stream().map(DtoMapper::toSpecialtyDto).collect(Collectors.toList());
        return new VetDto(vet.getId(), vet.getFirstName(), vet.getLastName(), specs);
    }

    public static SpecialtyDto toSpecialtyDto(Specialty s) {
        if (s == null) return null;
        return new SpecialtyDto(s.getId(), s.getName());
    }
}
