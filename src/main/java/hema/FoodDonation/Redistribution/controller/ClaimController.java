package hema.FoodDonation.Redistribution.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import hema.FoodDonation.Redistribution.model.Claim;
import hema.FoodDonation.Redistribution.service.ClaimService;

@RestController
@RequestMapping("/claims")
@CrossOrigin
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }
//http://localhost:8990/claims
    // Create Claim
    @PostMapping
    public Claim createClaim(@RequestBody Claim claim) {
        return claimService.createClaim(claim);
    }
//http://localhost:8990/claims
    // Get All Claims
    @GetMapping
    public List<Claim> getAllClaims() {
        return claimService.getAllClaims();
    }
//http://localhost:8990/claims/1
    // Get Claim By ID
    @GetMapping("/{id}")
    public Claim getClaimById(@PathVariable Long id) {
        return claimService.getClaimById(id);
    }
//http://localhost:8990/claims/1
    // Update Claim
    @PutMapping("/{id}")
    public Claim updateClaim(
            @PathVariable Long id,
            @RequestBody Claim claim) {
        return claimService.updateClaim(id, claim);
    }
//http://localhost:8990/claims/3
    // Delete Claim
    @DeleteMapping("/{id}")
    public String deleteClaim(@PathVariable Long id) {
        claimService.deleteClaim(id);
        return "Claim deleted successfully";
    }
}