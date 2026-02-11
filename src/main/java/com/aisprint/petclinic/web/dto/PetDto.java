package com.aisprint.petclinic.web.dto;

import java.time.LocalDate;
import java.util.List;

public record PetDto(Integer id, String name, LocalDate birthDate, PetTypeDto type, Integer ownerId, List<VisitDto> visits) {
}
