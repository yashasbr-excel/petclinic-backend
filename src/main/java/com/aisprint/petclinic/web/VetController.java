package com.aisprint.petclinic.web;

import com.aisprint.petclinic.model.Vet;
import com.aisprint.petclinic.service.ClinicService;
import com.aisprint.petclinic.web.dto.VetDto;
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
@RequestMapping("/api/vets")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class VetController {

    private final ClinicService clinicService;

    public VetController(ClinicService clinicService) {
        this.clinicService = clinicService;
    }

    @GetMapping
    public ResponseEntity<List<VetDto>> listVets() {
        Collection<Vet> vets = clinicService.findVets();
        List<VetDto> dtos = vets.stream().map(DtoMapper::toVetDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VetDto> getVet(@PathVariable int id) {
        Vet vet = clinicService.findVetById(id);
        if (vet == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(DtoMapper.toVetDto(vet));
    }
}
