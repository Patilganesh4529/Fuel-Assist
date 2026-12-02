
package com.fuelassist.fuel_assist.repository;

import com.fuelassist.fuel_assist.entity.FuelProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuelProviderRepository
        extends JpaRepository<FuelProvider, Long> {

}
