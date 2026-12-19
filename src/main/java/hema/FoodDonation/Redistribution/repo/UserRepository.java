package hema.FoodDonation.Redistribution.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import hema.FoodDonation.Redistribution.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    
   

    long countByEmailAndIdNot(String email, Long id);
}