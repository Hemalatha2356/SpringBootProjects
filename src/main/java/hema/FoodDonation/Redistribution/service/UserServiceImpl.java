package hema.FoodDonation.Redistribution.service;

import java.util.List;

import org.springframework.stereotype.Service;

import hema.FoodDonation.Redistribution.model.User;
import hema.FoodDonation.Redistribution.repo.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create User
    @Override
    public User createUser(User user) {

        if (user.getName() == null || user.getName().isBlank()) {
            throw new RuntimeException("Name is required");
        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new RuntimeException("Email is required");
        }

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new RuntimeException("Password cannot be empty");
        }

        if (user.getRole() == null || user.getRole().isBlank()) {
            throw new RuntimeException("Role is required");
        }

        String email = user.getEmail().trim().toLowerCase();

        // Prevent duplicate email during registration
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }

        user.setId(null);
        user.setEmail(email);
        user.setRole(user.getRole().trim().toUpperCase());

        return userRepository.save(user);
    }

    // Get All Users
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get User By ID
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: " + id));
    }

    // Update User
    @Override
    public User updateUser(Long id, User user) {

        User existingUser = getUserById(id);

        if (user.getName() == null || user.getName().isBlank()) {
            throw new RuntimeException("Name is required");
        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new RuntimeException("Email is required");
        }

        if (user.getRole() == null || user.getRole().isBlank()) {
            throw new RuntimeException("Role is required");
        }

        String email = user.getEmail().trim().toLowerCase();

        // Check duplicate email without querying a single-user result
        long otherUsers = userRepository.countByEmailAndIdNot(email, id);

        if (otherUsers > 0) {
            throw new RuntimeException("Email already exists for another user");
        }

        existingUser.setName(user.getName().trim());
        existingUser.setEmail(email);
        existingUser.setRole(user.getRole().trim().toUpperCase());

        // Keep existing password unchanged during profile update
        return userRepository.save(existingUser);
    }

    // Delete User
    @Override
    public void deleteUser(Long id) {

        User existingUser = getUserById(id);
        userRepository.delete(existingUser);
    }

    // Login User
    @Override
    public User login(String email, String password) {

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {
            throw new RuntimeException("Email and password are required");
        }

        String normalizedEmail = email.trim().toLowerCase();

        // Load all matches so duplicate existing emails don't cause
        // a non-unique-result exception.
        List<User> users = userRepository.findAll()
                .stream()
                .filter(u -> u.getEmail() != null
                        && u.getEmail().trim().equalsIgnoreCase(normalizedEmail))
                .toList();

        if (users.isEmpty()) {
            throw new RuntimeException("Invalid email or password");
        }

        // Match the password against the accounts using this email.
        List<User> matchingUsers = users.stream()
                .filter(u -> u.getPassword() != null
                        && u.getPassword().equals(password))
                .toList();

        if (matchingUsers.isEmpty()) {
            throw new RuntimeException("Invalid email or password");
        }

        if (matchingUsers.size() > 1) {
            throw new RuntimeException(
                    "Multiple accounts match this email and password. "
                    + "Please resolve duplicate email records.");
        }

        return matchingUsers.get(0);
    }
}