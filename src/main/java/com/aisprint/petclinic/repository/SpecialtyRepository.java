package com.aisprint.petclinic.repository;

import com.aisprint.petclinic.model.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SpecialtyRepository extends JpaRepository<Specialty, Integer> {

    @Query("SELECT s FROM Specialty s ORDER BY s.name")
    List<Specialty> findAllOrderByName();
}
