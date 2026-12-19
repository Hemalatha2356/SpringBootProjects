package hema.FoodDonation.Redistribution.service;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import hema.FoodDonation.Redistribution.model.Pickup;
import hema.FoodDonation.Redistribution.model.User;
import hema.FoodDonation.Redistribution.repo.PickupRepository;
import hema.FoodDonation.Redistribution.repo.UserRepository;
import hema.FoodDonation.Redistribution.repo.ClaimRepository;

@Service
public class PickupServiceImpl implements PickupService {

    private final PickupRepository pickupRepository;
    private final ClaimRepository claimRepository;
    private final UserRepository userRepository;

    private static final Set<String> ALLOWED_STATUSES =
            Set.of("PENDING", "IN_PROGRESS", "DELIVERED", "COMPLETED");

    public PickupServiceImpl(
            PickupRepository pickupRepository,
            ClaimRepository claimRepository,
            UserRepository userRepository) {

        this.pickupRepository = pickupRepository;
        this.claimRepository = claimRepository;
        this.userRepository = userRepository;
    }

    private void validatePickup(Pickup pickup) {

        if (pickup.getClaimId() == null) {
            throw new RuntimeException("Claim ID is required");
        }

        if (!claimRepository.existsById(pickup.getClaimId())) {
            throw new RuntimeException(
                    "Invalid Claim ID: " + pickup.getClaimId());
        }

        if (pickup.getVolunteerId() == null) {
            throw new RuntimeException("Volunteer ID is required");
        }

        User volunteer = userRepository.findById(pickup.getVolunteerId())
                .orElseThrow(() -> new RuntimeException(
                        "Volunteer not found with ID: "
                                + pickup.getVolunteerId()));

        if (volunteer.getRole() == null ||
                !volunteer.getRole().equalsIgnoreCase("VOLUNTEER")) {
            throw new RuntimeException(
                    "Selected user is not a VOLUNTEER");
        }

        if (pickup.getPickupLocation() == null ||
                pickup.getPickupLocation().isBlank()) {
            throw new RuntimeException("Pickup location is required");
        }

        if (pickup.getDeliveryStatus() == null ||
                pickup.getDeliveryStatus().isBlank()) {
            pickup.setDeliveryStatus("PENDING");
        }

        pickup.setDeliveryStatus(
                pickup.getDeliveryStatus().trim().toUpperCase());

        if (!ALLOWED_STATUSES.contains(pickup.getDeliveryStatus())) {
            throw new RuntimeException(
                    "Invalid delivery status. Allowed values: "
                            + ALLOWED_STATUSES);
        }
    }

    @Override
    public Pickup createPickup(Pickup pickup) {

        validatePickup(pickup);

        pickup.setId(null);

        return pickupRepository.save(pickup);
    }

    @Override
    public List<Pickup> getAllPickups() {
        return pickupRepository.findAll();
    }

    @Override
    public Pickup getPickupById(Long id) {

        return pickupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Pickup not found with ID: " + id));
    }

    @Override
    public Pickup updatePickup(Long id, Pickup pickup) {

        Pickup existingPickup = getPickupById(id);

        validatePickup(pickup);

        existingPickup.setClaimId(pickup.getClaimId());
        existingPickup.setVolunteerId(pickup.getVolunteerId());
        existingPickup.setPickupLocation(pickup.getPickupLocation());
        existingPickup.setDeliveryStatus(pickup.getDeliveryStatus());

        return pickupRepository.save(existingPickup);
    }

    @Override
    public void deletePickup(Long id) {

        Pickup existingPickup = getPickupById(id);

        pickupRepository.delete(existingPickup);
    }
}