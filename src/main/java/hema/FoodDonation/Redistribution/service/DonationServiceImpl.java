package hema.FoodDonation.Redistribution.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import hema.FoodDonation.Redistribution.model.Donation;
import hema.FoodDonation.Redistribution.model.User;
import hema.FoodDonation.Redistribution.repo.DonationRepository;
import hema.FoodDonation.Redistribution.repo.UserRepository;

@Service
public class DonationServiceImpl implements DonationService {

    private final DonationRepository donationRepository;
    private final UserRepository userRepository;

    private static final Set<String> ALLOWED_STATUSES =
            Set.of("AVAILABLE", "CLAIMED", "EXPIRED");

    public DonationServiceImpl(
            DonationRepository donationRepository,
            UserRepository userRepository) {

        this.donationRepository = donationRepository;
        this.userRepository = userRepository;
    }

    // Validate donation details
    private void validateDonation(Donation donation) {

        if (donation == null) {
            throw new RuntimeException("Donation details are required");
        }

        // Donor ID validation
        if (donation.getDonorId() == null
                || donation.getDonorId() <= 0) {
            throw new RuntimeException("Valid Donor ID is required");
        }

        // Check whether donor exists
        User donor = userRepository.findById(donation.getDonorId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Donor not found with ID: "
                                        + donation.getDonorId()));

        // Only DONOR role can create donations
        if (donor.getRole() == null
                || !donor.getRole().equalsIgnoreCase("DONOR")) {
            throw new RuntimeException("Selected user is not a DONOR");
        }

        // Food name validation
        if (donation.getFoodName() == null
                || donation.getFoodName().isBlank()) {
            throw new RuntimeException("Food name is required");
        }

        // Quantity validation
        if (donation.getQuantity() == null
                || donation.getQuantity() <= 0) {
            throw new RuntimeException(
                    "Food quantity must be greater than zero");
        }

        // Location validation
        if (donation.getLocation() == null
                || donation.getLocation().isBlank()) {
            throw new RuntimeException("Food location is required");
        }

        // Expiry time validation
        if (donation.getExpiryTime() == null) {
            throw new RuntimeException("Expiry time is required");
        }

        if (!donation.getExpiryTime().isAfter(LocalDateTime.now())) {
            throw new RuntimeException(
                    "Food expiry time must be in the future");
        }

        // Status validation
        if (donation.getStatus() != null
                && !donation.getStatus().isBlank()) {

            String status = donation.getStatus()
                    .trim().toUpperCase();

            if (!ALLOWED_STATUSES.contains(status)) {
                throw new RuntimeException("Invalid donation status");
            }

            donation.setStatus(status);
        }
    }

    @Override
    public Donation createDonation(Donation donation) {

        validateDonation(donation);

        if (donation.getStatus() == null
                || donation.getStatus().isBlank()) {
            donation.setStatus("AVAILABLE");
        }

        donation.setId(null);

        return donationRepository.save(donation);
    }

    @Override
    public List<Donation> getAllDonations() {
        return donationRepository.findAll();
    }

    @Override
    public Donation getDonationById(Long id) {

        return donationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Donation not found with id: " + id));
    }

    @Override
    public Donation updateDonation(
            Long id, Donation updatedDonation) {

        Donation existingDonation = getDonationById(id);

        validateDonation(updatedDonation);

        existingDonation.setDonorId(updatedDonation.getDonorId());
        existingDonation.setFoodName(updatedDonation.getFoodName());
        existingDonation.setQuantity(updatedDonation.getQuantity());
        existingDonation.setExpiryTime(updatedDonation.getExpiryTime());
        existingDonation.setLocation(updatedDonation.getLocation());

        if (updatedDonation.getStatus() != null
                && !updatedDonation.getStatus().isBlank()) {

            existingDonation.setStatus(
                    updatedDonation.getStatus().trim().toUpperCase());
        }

        return donationRepository.save(existingDonation);
    }

    @Override
    public void deleteDonation(Long id) {

        Donation existingDonation = getDonationById(id);

        donationRepository.delete(existingDonation);
    }
}