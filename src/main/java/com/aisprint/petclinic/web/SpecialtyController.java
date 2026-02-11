package com.aisprint.petclinic.web;

import com.aisprint.petclinic.model.Specialty;
import com.aisprint.petclinic.service.ClinicService;
import com.aisprint.petclinic.web.dto.SpecialtyDto;
import com.aisprint.petclinic.web.util.DtoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/specialties")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class SpecialtyController {

    private final ClinicService clinicService;

    public SpecialtyController(ClinicService clinicService) {
        this.clinicService = clinicService;
    }

    @GetMapping
    public ResponseEntity<List<SpecialtyDto>> listSpecialties() {
        List<Specialty> specialties = clinicService.findAllSpecialties();
        List<SpecialtyDto> dtos = specialties.stream().map(DtoMapper::toSpecialtyDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SpecialtyDto> getSpecialty(@PathVariable int id) {
        Specialty specialty = clinicService.findSpecialtyById(id);
        if (specialty == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(DtoMapper.toSpecialtyDto(specialty));
    }
}
