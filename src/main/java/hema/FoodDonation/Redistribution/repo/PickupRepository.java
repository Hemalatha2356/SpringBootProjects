package hema.FoodDonation.Redistribution.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hema.FoodDonation.Redistribution.model.Pickup;

@Repository
public interface PickupRepository extends JpaRepository<Pickup, Long> {

}