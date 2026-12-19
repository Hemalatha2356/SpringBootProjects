package hema.FoodDonation.Redistribution.service;

import java.util.List;
import hema.FoodDonation.Redistribution.model.User;

public interface UserService {

    User createUser(User user);

    List<User> getAllUsers();

    User getUserById(Long id);
    User login(String email, String password);

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}