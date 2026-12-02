
package com.fuelassist.fuel_assist.controller;

import com.fuelassist.fuel_assist.entity.EmergencyRequest;
import com.fuelassist.fuel_assist.entity.FuelProvider;
import com.fuelassist.fuel_assist.entity.DeliveryDetails;

import com.fuelassist.fuel_assist.repository.EmergencyRequestRepository;
import com.fuelassist.fuel_assist.repository.FuelProviderRepository;
import com.fuelassist.fuel_assist.repository.DeliveryDetailsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class EmergencyRequestController {

    @Autowired
    private EmergencyRequestRepository requestRepository;

    @Autowired
    private FuelProviderRepository providerRepository;

    @Autowired
    private DeliveryDetailsRepository deliveryRepository;

    // 1. CREATE EMERGENCY REQUEST
    @PostMapping("/add")
    public EmergencyRequest createRequest(
            @RequestBody EmergencyRequest request) {

        request.setStatus("PENDING");

        return requestRepository.save(request);
    }

    // 2. GET ALL EMERGENCY REQUESTS
    @GetMapping
    public List<EmergencyRequest> getAllRequests() {

        return requestRepository.findAll();
    }

    // 3. GET REQUEST BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getRequestById(
            @PathVariable Long id) {

        return requestRepository.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 4. GET REQUESTS BY USER ID
    @GetMapping("/user/{userId}")
    public List<EmergencyRequest> getRequestsByUser(
            @PathVariable Long userId) {

        return requestRepository.findByUserId(userId);
    }

    // 5. UPDATE REQUEST STATUS AND AUTO-ASSIGN PROVIDER
    @PutMapping("/{id}/status")
    @Transactional
    public ResponseEntity<?> updateRequestStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        EmergencyRequest request = requestRepository
                .findById(id)
                .orElse(null);

        if (request == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Emergency request not found."));
        }

        String newStatus = status.trim().toUpperCase();

        // Automatically assign provider when request is approved
        if ("APPROVED".equals(newStatus)) {

            // Prevent duplicate delivery assignments
            List<DeliveryDetails> existingDeliveries =
                    deliveryRepository.findByRequestId(id);

            if (!existingDeliveries.isEmpty()) {
                request.setStatus("APPROVED");
                return ResponseEntity.ok(
                        requestRepository.save(request)
                );
            }

            // Find available providers with valid coordinates
            List<FuelProvider> availableProviders =
                    providerRepository.findAll()
                            .stream()
                            .filter(FuelProvider::isAvailable)
                            .filter(provider ->
                                    provider.getLatitude() != null
                                    && provider.getLongitude() != null)
                            .toList();

            if (availableProviders.isEmpty()) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of(
                                "message",
                                "No available fuel provider with valid GPS coordinates."
                        ));
            }

            // Find the nearest provider
            FuelProvider nearestProvider =
                    availableProviders.stream()
                            .min(Comparator.comparingDouble(provider ->
                                    calculateDistance(
                                            request.getLatitude(),
                                            request.getLongitude(),
                                            provider.getLatitude(),
                                            provider.getLongitude()
                                    )))
                            .orElse(null);

            if (nearestProvider == null) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of("message", "Provider assignment failed."));
            }

            // Create delivery record
            DeliveryDetails delivery = new DeliveryDetails();

            delivery.setRequestId(request.getId());
            delivery.setProviderId(nearestProvider.getId());
            delivery.setDeliveryAddress(request.getPickupAddress());
            delivery.setDeliveryStatus("ASSIGNED");

            deliveryRepository.save(delivery);

            // Mark provider as unavailable
            nearestProvider.setAvailable(false);
            providerRepository.save(nearestProvider);

            // Approve emergency request
            request.setStatus("APPROVED");

            EmergencyRequest savedRequest =
                    requestRepository.save(request);

            return ResponseEntity.ok(savedRequest);
        }

        // Update other statuses normally
        request.setStatus(newStatus);

        return ResponseEntity.ok(requestRepository.save(request));
    }

    // 6. DELETE REQUEST
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRequest(@PathVariable Long id) {

        if (!requestRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Emergency request not found."));
        }

        requestRepository.deleteById(id);

        return ResponseEntity.ok(
                Map.of("message", "Emergency request deleted successfully!")
        );
    }

    // 7. CALCULATE DISTANCE USING HAVERSINE FORMULA
    private double calculateDistance(
            double lat1,
            double lon1,
            double lat2,
            double lon2) {

        final double earthRadius = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a =
                Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2)
                * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(
                Math.sqrt(a),
                Math.sqrt(1 - a)
        );

        return earthRadius * c;
    }
}
