package hema.FoodDonation.Redistribution.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hema.FoodDonation.Redistribution.model.Claim;

//Claim — NGO food request details.
//
//Long — claim ID type.
@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

}