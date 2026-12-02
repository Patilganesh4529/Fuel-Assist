
package com.fuelassist.fuel_assist.controller;

import com.fuelassist.fuel_assist.entity.FuelProvider;
import com.fuelassist.fuel_assist.repository.FuelProviderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/providers")
@CrossOrigin(origins = "*")
public class FuelProviderController {

    @Autowired
    private FuelProviderRepository fuelProviderRepository;

    // 1. ADD FUEL PROVIDER
    @PostMapping("/add")
    public FuelProvider addProvider(
            @RequestBody FuelProvider provider) {

        return fuelProviderRepository.save(provider);
    }

    // 2. GET ALL FUEL PROVIDERS
    @GetMapping
    public List<FuelProvider> getAllProviders() {

        return fuelProviderRepository.findAll();
    }

    // 3. GET PROVIDER BY ID
    @GetMapping("/{id}")
    public FuelProvider getProviderById(
            @PathVariable Long id) {

        return fuelProviderRepository.findById(id)
                .orElse(null);
    }

    // 4. UPDATE FUEL PROVIDER
    @PutMapping("/{id}")
    public FuelProvider updateProvider(
            @PathVariable Long id,
            @RequestBody FuelProvider updatedProvider) {

        FuelProvider provider = fuelProviderRepository
                .findById(id)
                .orElse(null);

        if (provider == null) {
            return null;
        }

        provider.setProviderName(updatedProvider.getProviderName());
        provider.setPhone(updatedProvider.getPhone());
        provider.setEmail(updatedProvider.getEmail());
        provider.setAddress(updatedProvider.getAddress());
        provider.setLatitude(updatedProvider.getLatitude());
        provider.setLongitude(updatedProvider.getLongitude());
        provider.setAvailable(updatedProvider.isAvailable());

        return fuelProviderRepository.save(provider);
    }

    // 5. DELETE FUEL PROVIDER
    @DeleteMapping("/{id}")
    public String deleteProvider(@PathVariable Long id) {

        if (!fuelProviderRepository.existsById(id)) {
            return "Fuel provider not found!";
        }

        fuelProviderRepository.deleteById(id);

        return "Fuel provider deleted successfully!";
    }
}
