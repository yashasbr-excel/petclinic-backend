package com.aisprint.petclinic.web;

import com.aisprint.petclinic.model.PetType;
import com.aisprint.petclinic.service.ClinicService;
import com.aisprint.petclinic.web.dto.PetTypeDto;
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
@RequestMapping("/api/pettypes")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class PetTypeController {

    private final ClinicService clinicService;

    public PetTypeController(ClinicService clinicService) {
        this.clinicService = clinicService;
    }

    @GetMapping
    public ResponseEntity<List<PetTypeDto>> listPetTypes() {
        List<PetType> types = clinicService.findAllPetTypes();
        List<PetTypeDto> dtos = types.stream().map(DtoMapper::toPetTypeDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetTypeDto> getPetType(@PathVariable int id) {
        PetType type = clinicService.findPetTypeById(id);
        if (type == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(DtoMapper.toPetTypeDto(type));
    }
}
