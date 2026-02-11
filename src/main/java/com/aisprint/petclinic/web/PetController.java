package com.aisprint.petclinic.web;

import com.aisprint.petclinic.model.Pet;
import com.aisprint.petclinic.service.ClinicService;
import com.aisprint.petclinic.web.dto.PetDto;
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
@RequestMapping("/api/pets")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class PetController {

    private final ClinicService clinicService;

    public PetController(ClinicService clinicService) {
        this.clinicService = clinicService;
    }

    @GetMapping
    public ResponseEntity<List<PetDto>> listPets() {
        Collection<Pet> pets = clinicService.findAllPets();
        List<PetDto> dtos = pets.stream().map(DtoMapper::toPetDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetDto> getPet(@PathVariable int id) {
        Pet pet = clinicService.findPetById(id);
        if (pet == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(DtoMapper.toPetDto(pet));
    }
}
