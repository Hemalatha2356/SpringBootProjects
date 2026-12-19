
package hema.FoodDonation.Redistribution.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import hema.FoodDonation.Redistribution.model.Claim;
import hema.FoodDonation.Redistribution.model.Donation;
import hema.FoodDonation.Redistribution.repo.ClaimRepository;
import hema.FoodDonation.Redistribution.repo.DonationRepository;

@Service
public class ClaimServiceImpl implements ClaimService {

    private final ClaimRepository claimRepository;
    private final DonationRepository donationRepository;

    public ClaimServiceImpl(
            ClaimRepository claimRepository,
            DonationRepository donationRepository) {
        this.claimRepository = claimRepository;
        this.donationRepository = donationRepository;
    }

    @Override
    public Claim createClaim(Claim claim) {

        if (claim.getDonationId() == null) {
            throw new RuntimeException("Donation ID is required");
        }

        if (claim.getNgoId() == null) {
            throw new RuntimeException("NGO ID is required");
        }

        if (claim.getRequestedQuantity() == null
                || claim.getRequestedQuantity() <= 0) {
            throw new RuntimeException(
                    "Requested quantity must be greater than zero");
        }

        Donation donation = donationRepository
                .findById(claim.getDonationId())
                .orElseThrow(() -> new RuntimeException(
                        "Donation not found: " + claim.getDonationId()));

        if (donation.getQuantity() == null
                || claim.getRequestedQuantity() > donation.getQuantity()) {
            throw new RuntimeException(
                    "Requested quantity exceeds available food quantity");
        }

        if (donation.getExpiryTime() == null
                || !donation.getExpiryTime().isAfter(LocalDateTime.now())) {
            throw new RuntimeException("Food donation has expired");
        }

        if (!"AVAILABLE".equalsIgnoreCase(donation.getStatus())) {
            throw new RuntimeException("Food donation is not available");
        }

        claim.setId(null);
        claim.setStatus("PENDING");

        return claimRepository.save(claim);
    }

    @Override
    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }

    @Override
    public Claim getClaimById(Long id) {
        return claimRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Claim not found: " + id));
    }

    @Override
    public Claim updateClaim(Long id, Claim updatedClaim) {

        Claim existingClaim = getClaimById(id);

        String status = updatedClaim.getStatus();

        if (status == null || status.isBlank()) {
            throw new RuntimeException("Claim status is required");
        }

        if (!status.equals("PENDING")
                && !status.equals("APPROVED")
                && !status.equals("REJECTED")) {
            throw new RuntimeException(
                    "Status must be PENDING, APPROVED or REJECTED");
        }

        existingClaim.setStatus(status);

        return claimRepository.save(existingClaim);
    }

    @Override
    public void deleteClaim(Long id) {
        Claim existingClaim = getClaimById(id);
        claimRepository.delete(existingClaim);
    }
}
