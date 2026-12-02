
package com.fuelassist.fuel_assist.controller;

import com.fuelassist.fuel_assist.repository.UserRepository;
import com.fuelassist.fuel_assist.repository.PetrolBunkRepository;
import com.fuelassist.fuel_assist.repository.FuelProviderRepository;
import com.fuelassist.fuel_assist.repository.EmergencyRequestRepository;
import com.fuelassist.fuel_assist.repository.DeliveryDetailsRepository;
import com.fuelassist.fuel_assist.repository.PaymentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/dashboard")
@CrossOrigin(origins = "*")
public class AdminDashboardController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PetrolBunkRepository petrolBunkRepository;

    @Autowired
    private FuelProviderRepository fuelProviderRepository;

    @Autowired
    private EmergencyRequestRepository emergencyRequestRepository;

    @Autowired
    private DeliveryDetailsRepository deliveryDetailsRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @GetMapping("/summary")
    public Map<String, Long> getDashboardSummary() {

        return Map.of(
            "totalUsers", userRepository.count(),
            "totalPetrolBunks", petrolBunkRepository.count(),
            "totalFuelProviders", fuelProviderRepository.count(),
            "totalEmergencyRequests", emergencyRequestRepository.count(),
            "totalDeliveries", deliveryDetailsRepository.count(),
            "totalPayments", paymentRepository.count()
        );
    }
}
