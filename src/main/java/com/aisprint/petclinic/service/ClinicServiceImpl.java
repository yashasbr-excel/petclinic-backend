package com.aisprint.petclinic.service;

import com.aisprint.petclinic.model.Owner;
import com.aisprint.petclinic.model.Pet;
import com.aisprint.petclinic.model.PetType;
import com.aisprint.petclinic.model.Specialty;
import com.aisprint.petclinic.model.Vet;
import com.aisprint.petclinic.model.Visit;
import com.aisprint.petclinic.repository.OwnerRepository;
import com.aisprint.petclinic.repository.PetRepository;
import com.aisprint.petclinic.repository.PetTypeRepository;
import com.aisprint.petclinic.repository.SpecialtyRepository;
import com.aisprint.petclinic.repository.VetRepository;
import com.aisprint.petclinic.repository.VisitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

@Service
public class ClinicServiceImpl implements ClinicService {

    private final PetRepository petRepository;
    private final VetRepository vetRepository;
    private final OwnerRepository ownerRepository;
    private final VisitRepository visitRepository;
    private final SpecialtyRepository specialtyRepository;
    private final PetTypeRepository petTypeRepository;

    public ClinicServiceImpl(PetRepository petRepository,
                             VetRepository vetRepository,
                             OwnerRepository ownerRepository,
                             VisitRepository visitRepository,
                             SpecialtyRepository specialtyRepository,
                             PetTypeRepository petTypeRepository) {
        this.petRepository = petRepository;
        this.vetRepository = vetRepository;
        this.ownerRepository = ownerRepository;
        this.visitRepository = visitRepository;
        this.specialtyRepository = specialtyRepository;
        this.petTypeRepository = petTypeRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Pet findPetById(int id) {
        return petRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<Pet> findAllPets() {
        return petRepository.findAll();
    }

    @Override
    @Transactional
    public void savePet(Pet pet) {
        petRepository.save(pet);
    }

    @Override
    @Transactional
    public void deletePet(Pet pet) {
        petRepository.delete(pet);
    }

    @Override
    @Transactional(readOnly = true)
    public Owner findOwnerById(int id) {
        return ownerRepository.findByIdWithPets(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<Owner> findAllOwners() {
        return ownerRepository.findAllWithPets();
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<Owner> findOwnerByLastName(String lastName) {
        return ownerRepository.findByLastName(lastName);
    }

    @Override
    @Transactional
    public void saveOwner(Owner owner) {
        ownerRepository.save(owner);
    }

    @Override
    @Transactional
    public void deleteOwner(Owner owner) {
        ownerRepository.delete(owner);
    }

    @Override
    @Transactional(readOnly = true)
    public Vet findVetById(int id) {
        return vetRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<Vet> findVets() {
        return vetRepository.findAllWithSpecialties();
    }

    @Override
    @Transactional
    public void saveVet(Vet vet) {
        vetRepository.save(vet);
    }

    @Override
    @Transactional
    public void deleteVet(Vet vet) {
        vetRepository.delete(vet);
    }

    @Override
    @Transactional(readOnly = true)
    public Visit findVisitById(int visitId) {
        return visitRepository.findById(visitId).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<Visit> findVisitsByPetId(int petId) {
        return visitRepository.findByPetId(petId);
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<Visit> findAllVisits() {
        return visitRepository.findAll();
    }

    @Override
    @Transactional
    public void saveVisit(Visit visit) {
        visitRepository.save(visit);
    }

    @Override
    @Transactional
    public void deleteVisit(Visit visit) {
        visitRepository.delete(visit);
    }

    @Override
    @Transactional(readOnly = true)
    public PetType findPetTypeById(int petTypeId) {
        return petTypeRepository.findById(petTypeId).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PetType> findAllPetTypes() {
        return petTypeRepository.findAllOrderByName();
    }

    @Override
    @Transactional
    public void savePetType(PetType petType) {
        petTypeRepository.save(petType);
    }

    @Override
    @Transactional
    public void deletePetType(PetType petType) {
        petTypeRepository.delete(petType);
    }

    @Override
    @Transactional(readOnly = true)
    public Specialty findSpecialtyById(int specialtyId) {
        return specialtyRepository.findById(specialtyId).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Specialty> findAllSpecialties() {
        return specialtyRepository.findAllOrderByName();
    }

    @Override
    @Transactional
    public void saveSpecialty(Specialty specialty) {
        specialtyRepository.save(specialty);
    }

    @Override
    @Transactional
    public void deleteSpecialty(Specialty specialty) {
        specialtyRepository.delete(specialty);
    }
}
