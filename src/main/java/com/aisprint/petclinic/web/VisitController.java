package com.aisprint.petclinic.web;

import com.aisprint.petclinic.model.Visit;
import com.aisprint.petclinic.service.ClinicService;
import com.aisprint.petclinic.web.dto.VisitDto;
import com.aisprint.petclinic.web.util.DtoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/visits")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class VisitController {

    private final ClinicService clinicService;

    public VisitController(ClinicService clinicService) {
        this.clinicService = clinicService;
    }

    @GetMapping
    public ResponseEntity<List<VisitDto>> listVisits() {
        Collection<Visit> visits = clinicService.findAllVisits();
        List<VisitDto> dtos = visits.stream().map(DtoMapper::toVisitDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/pet/{petId}")
    public ResponseEntity<List<VisitDto>> listVisitsByPet(@PathVariable int petId) {
        Collection<Visit> visits = clinicService.findVisitsByPetId(petId);
        List<VisitDto> dtos = visits.stream().map(DtoMapper::toVisitDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VisitDto> getVisit(@PathVariable int id) {
        Visit visit = clinicService.findVisitById(id);
        if (visit == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(DtoMapper.toVisitDto(visit));
    }
}
