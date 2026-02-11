package com.aisprint.petclinic.service;

import com.aisprint.petclinic.model.Owner;
import com.aisprint.petclinic.model.Pet;
import com.aisprint.petclinic.model.PetType;
import com.aisprint.petclinic.model.Specialty;
import com.aisprint.petclinic.model.Vet;
import com.aisprint.petclinic.model.Visit;

import java.util.Collection;
import java.util.List;

public interface ClinicService {

    Pet findPetById(int id);

    Collection<Pet> findAllPets();

    void savePet(Pet pet);

    void deletePet(Pet pet);

    Owner findOwnerById(int id);

    Collection<Owner> findAllOwners();

    Collection<Owner> findOwnerByLastName(String lastName);

    void saveOwner(Owner owner);

    void deleteOwner(Owner owner);

    Vet findVetById(int id);

    Collection<Vet> findVets();

    void saveVet(Vet vet);

    void deleteVet(Vet vet);

    Visit findVisitById(int visitId);

    Collection<Visit> findVisitsByPetId(int petId);

    Collection<Visit> findAllVisits();

    void saveVisit(Visit visit);

    void deleteVisit(Visit visit);

    PetType findPetTypeById(int petTypeId);

    List<PetType> findAllPetTypes();

    void savePetType(PetType petType);

    void deletePetType(PetType petType);

    Specialty findSpecialtyById(int specialtyId);

    List<Specialty> findAllSpecialties();

    void saveSpecialty(Specialty specialty);

    void deleteSpecialty(Specialty specialty);
}
