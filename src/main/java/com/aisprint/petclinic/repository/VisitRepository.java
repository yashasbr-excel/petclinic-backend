package com.aisprint.petclinic.repository;

import com.aisprint.petclinic.model.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VisitRepository extends JpaRepository<Visit, Integer> {

    @Query("SELECT visit FROM Visit visit WHERE visit.pet.id = :petId ORDER BY visit.date DESC")
    List<Visit> findByPetId(@Param("petId") Integer petId);
}
