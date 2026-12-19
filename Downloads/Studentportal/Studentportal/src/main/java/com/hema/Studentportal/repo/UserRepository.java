package com.hema.Studentportal.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hema.Studentportal.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);
}