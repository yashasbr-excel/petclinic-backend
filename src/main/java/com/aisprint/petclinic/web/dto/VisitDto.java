package com.aisprint.petclinic.web.dto;

import java.time.LocalDate;

public record VisitDto(Integer id, LocalDate date, String description, Integer petId) {
}
