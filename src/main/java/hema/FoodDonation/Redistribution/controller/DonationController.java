package hema.FoodDonation.Redistribution.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import hema.FoodDonation.Redistribution.model.Donation;
import hema.FoodDonation.Redistribution.service.DonationService;

@RestController
@RequestMapping("/donations")
@CrossOrigin(origins = "http://localhost:5173")
public class DonationController {

    private final DonationService donationService;

    public DonationController(DonationService donationService) {
        this.donationService = donationService;
    }
//http://localhost:8990/donations
    // Create Donation
    @PostMapping
    public Donation createDonation(@RequestBody Donation donation) {
        return donationService.createDonation(donation);
    }
  //  http://localhost:8990/donations
    // Get All Donations
    @GetMapping
    public List<Donation> getAllDonations() {
        return donationService.getAllDonations();
    }
//http://localhost:8990/donations/1
    // Get Donation By ID
    @GetMapping("/{id}")
    public Donation getDonationById(@PathVariable Long id) {
        return donationService.getDonationById(id);
    }
//http://localhost:8990/donations/1
    // Update Donation
    @PutMapping("/{id}")
    public Donation updateDonation(
            @PathVariable Long id,
            @RequestBody Donation donation) {
        return donationService.updateDonation(id, donation);
    }
//http://localhost:8990/donations/1
    // Delete Donation
    @DeleteMapping("/{id}")
    public String deleteDonation(@PathVariable Long id) {
        donationService.deleteDonation(id);
        return "Donation deleted successfully";
    }
}