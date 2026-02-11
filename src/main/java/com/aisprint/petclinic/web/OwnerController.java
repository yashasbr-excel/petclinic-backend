package com.aisprint.petclinic.web;

import com.aisprint.petclinic.model.Owner;
import com.aisprint.petclinic.service.ClinicService;
import com.aisprint.petclinic.web.dto.OwnerDto;
import com.aisprint.petclinic.web.util.DtoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/owners")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class OwnerController {

    private final ClinicService clinicService;

    public OwnerController(ClinicService clinicService) {
        this.clinicService = clinicService;
    }

    @GetMapping
    public ResponseEntity<List<OwnerDto>> listOwners(@RequestParam(required = false) String lastName) {
        Collection<Owner> owners = lastName != null && !lastName.isBlank()
                ? clinicService.findOwnerByLastName(lastName)
                : clinicService.findAllOwners();
        if (owners.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<OwnerDto> dtos = owners.stream().map(DtoMapper::toOwnerDto).collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OwnerDto> getOwner(@PathVariable int id) {
        Owner owner = clinicService.findOwnerById(id);
        if (owner == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(DtoMapper.toOwnerDto(owner));
    }
}
