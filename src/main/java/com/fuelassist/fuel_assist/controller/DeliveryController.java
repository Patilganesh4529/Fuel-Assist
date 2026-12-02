
package com.fuelassist.fuel_assist.controller;

import com.fuelassist.fuel_assist.entity.DeliveryDetails;
import com.fuelassist.fuel_assist.entity.FuelProvider;
import com.fuelassist.fuel_assist.repository.DeliveryDetailsRepository;
import com.fuelassist.fuel_assist.repository.FuelProviderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
@CrossOrigin(origins = "*")
public class DeliveryController {

    @Autowired
    private DeliveryDetailsRepository deliveryRepository;

    @Autowired
    private FuelProviderRepository providerRepository;

    // 1. CREATE DELIVERY
    @PostMapping("/add")
    public DeliveryDetails addDelivery(
            @RequestBody DeliveryDetails delivery) {

        delivery.setDeliveryStatus("ASSIGNED");

        return deliveryRepository.save(delivery);
    }

    // 2. GET ALL DELIVERIES
    @GetMapping
    public List<DeliveryDetails> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    // 3. GET DELIVERY BY ID
    @GetMapping("/{id}")
    public DeliveryDetails getDeliveryById(
            @PathVariable Long id) {

        return deliveryRepository.findById(id)
                .orElse(null);
    }

    // 4. GET DELIVERIES BY REQUEST ID
    @GetMapping("/request/{requestId}")
    public List<DeliveryDetails> getByRequestId(
            @PathVariable Long requestId) {

        return deliveryRepository.findByRequestId(requestId);
    }

    // 5. GET DELIVERIES BY PROVIDER ID
    @GetMapping("/provider/{providerId}")
    public List<DeliveryDetails> getByProviderId(
            @PathVariable Long providerId) {

        return deliveryRepository.findByProviderId(providerId);
    }

    // 6. UPDATE DELIVERY STATUS
    @PutMapping("/{id}/status")
    public DeliveryDetails updateDeliveryStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        DeliveryDetails delivery = deliveryRepository
                .findById(id)
                .orElse(null);

        if (delivery == null) {
            return null;
        }

        String newStatus = status.toUpperCase();

        delivery.setDeliveryStatus(newStatus);

        if ("COMPLETED".equals(newStatus)) {

            if (delivery.getCompletedTime() == null) {
                delivery.setCompletedTime(LocalDateTime.now());
            }

            // Make assigned provider available again
            FuelProvider provider = providerRepository
                    .findById(delivery.getProviderId())
                    .orElse(null);

            if (provider != null) {
                provider.setAvailable(true);
                providerRepository.save(provider);
            }
        }

        return deliveryRepository.save(delivery);
    }

    // 7. DELETE DELIVERY
    @DeleteMapping("/{id}")
    public String deleteDelivery(@PathVariable Long id) {

        if (!deliveryRepository.existsById(id)) {
            return "Delivery not found!";
        }

        deliveryRepository.deleteById(id);

        return "Delivery deleted successfully!";
    }
}
