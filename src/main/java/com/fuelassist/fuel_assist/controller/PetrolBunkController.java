
package com.fuelassist.fuel_assist.controller;

import com.fuelassist.fuel_assist.entity.PetrolBunk;
import com.fuelassist.fuel_assist.repository.PetrolBunkRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bunks")
@CrossOrigin(origins = "*")
public class PetrolBunkController {

    @Autowired
    private PetrolBunkRepository petrolBunkRepository;

    // 1. ADD PETROL BUNK
    @PostMapping("/add")
    public PetrolBunk addPetrolBunk(@RequestBody PetrolBunk petrolBunk) {
        return petrolBunkRepository.save(petrolBunk);
    }

    // 2. GET ALL PETROL BUNKS
    @GetMapping
    public List<PetrolBunk> getAllPetrolBunks() {
        return petrolBunkRepository.findAll();
    }

    // 3. GET PETROL BUNK BY ID
    @GetMapping("/{id}")
    public PetrolBunk getPetrolBunkById(@PathVariable Long id) {
        return petrolBunkRepository.findById(id)
                .orElse(null);
    }

    // 4. UPDATE PETROL BUNK
    @PutMapping("/{id}")
    public PetrolBunk updatePetrolBunk(
            @PathVariable Long id,
            @RequestBody PetrolBunk updatedBunk) {

        PetrolBunk bunk = petrolBunkRepository.findById(id)
                .orElse(null);

        if (bunk == null) {
            return null;
        }

        bunk.setBunkName(updatedBunk.getBunkName());
        bunk.setAddress(updatedBunk.getAddress());
        bunk.setPhone(updatedBunk.getPhone());
        bunk.setLatitude(updatedBunk.getLatitude());
        bunk.setLongitude(updatedBunk.getLongitude());
        bunk.setOpeningHours(updatedBunk.getOpeningHours());

        return petrolBunkRepository.save(bunk);
    }

    // 5. DELETE PETROL BUNK
    @DeleteMapping("/{id}")
    public String deletePetrolBunk(@PathVariable Long id) {

        if (!petrolBunkRepository.existsById(id)) {
            return "Petrol bunk not found!";
        }

        petrolBunkRepository.deleteById(id);

        return "Petrol bunk deleted successfully!";
    }
}
