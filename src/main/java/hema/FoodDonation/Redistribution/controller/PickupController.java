package hema.FoodDonation.Redistribution.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import hema.FoodDonation.Redistribution.model.Pickup;
import hema.FoodDonation.Redistribution.service.PickupService;

@RestController
@RequestMapping("/pickups")
@CrossOrigin
public class PickupController {

    private final PickupService pickupService;

    public PickupController(PickupService pickupService) {
        this.pickupService = pickupService;
    }

    // Create Pickup
    @PostMapping
    public Pickup createPickup(@RequestBody Pickup pickup) {
        return pickupService.createPickup(pickup);
    }

    // Get All Pickups
    @GetMapping
    public List<Pickup> getAllPickups() {
        return pickupService.getAllPickups();
    }

    // Get Pickup By ID
    @GetMapping("/{id}")
    public Pickup getPickupById(@PathVariable Long id) {
        return pickupService.getPickupById(id);
    }

    // Update Pickup
    @PutMapping("/{id}")
    public Pickup updatePickup(
            @PathVariable Long id,
            @RequestBody Pickup pickup) {
        return pickupService.updatePickup(id, pickup);
    }

    // Delete Pickup
    @DeleteMapping("/{id}")
    public String deletePickup(@PathVariable Long id) {
        pickupService.deletePickup(id);
        return "Pickup deleted successfully";
    }
}