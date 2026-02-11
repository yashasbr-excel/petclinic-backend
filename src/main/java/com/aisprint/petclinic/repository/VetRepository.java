package com.aisprint.petclinic.repository;

import com.aisprint.petclinic.model.Vet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;

public interface VetRepository extends JpaRepository<Vet, Integer> {

    @Query("SELECT vet FROM Vet vet LEFT JOIN FETCH vet.specialties")
    Collection<Vet> findAllWithSpecialties();

    @Query("SELECT vet FROM Vet vet LEFT JOIN FETCH vet.specialties WHERE vet.id = :id")
    Vet findByIdWithSpecialties(@Param("id") int id);
}
