
package com.fuelassist.fuel_assist.repository;

import com.fuelassist.fuel_assist.entity.PetrolBunk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PetrolBunkRepository
        extends JpaRepository<PetrolBunk, Long> {

}
