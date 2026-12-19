package hema.FoodDonation.Redistribution.service;

import java.util.List;

import hema.FoodDonation.Redistribution.model.Claim;

public interface ClaimService {

    Claim createClaim(Claim claim);

    List<Claim> getAllClaims();

    Claim getClaimById(Long id);

    Claim updateClaim(Long id, Claim claim);

    void deleteClaim(Long id);
}