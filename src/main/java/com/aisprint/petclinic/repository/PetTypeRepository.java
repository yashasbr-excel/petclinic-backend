package com.aisprint.petclinic.repository;

import com.aisprint.petclinic.model.PetType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PetTypeRepository extends JpaRepository<PetType, Integer> {

    @Query("SELECT pt FROM PetType pt ORDER BY pt.name")
    List<PetType> findAllOrderByName();

    @Query("SELECT pt FROM PetType pt WHERE pt.name = :name")
    PetType findByName(@Param("name") String name);
}
