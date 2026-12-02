
package com.fuelassist.fuel_assist.repository;

import com.fuelassist.fuel_assist.entity.DeliveryDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryDetailsRepository
        extends JpaRepository<DeliveryDetails, Long> {

    List<DeliveryDetails> findByRequestId(Long requestId);

    List<DeliveryDetails> findByProviderId(Long providerId);
}
