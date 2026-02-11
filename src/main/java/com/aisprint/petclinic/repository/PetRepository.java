package com.aisprint.petclinic.repository;

import com.aisprint.petclinic.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PetRepository extends JpaRepository<Pet, Integer> {

    @Query("SELECT pet FROM Pet pet LEFT JOIN FETCH pet.owner LEFT JOIN FETCH pet.type WHERE pet.id = :id")
    Pet findByIdWithDetails(@Param("id") int id);
}
