package hema.FoodDonation.Redistribution.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hema.FoodDonation.Redistribution.model.Donation;

@Repository
public interface DonationRepository
        extends JpaRepository<Donation, Long> {

}