package com.example.crudapp.repository;

import com.example.crudapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email
    Optional<User> findByEmail(String email);

    // Find users by name containing (case insensitive)
    List<User> findByNameContainingIgnoreCase(String name);

    // Check if email exists
    boolean existsByEmail(String email);

    // Custom query to find users by name or email
    @Query("SELECT u FROM User u WHERE u.name LIKE %:keyword% OR u.email LIKE %:keyword%")
    List<User> findByNameOrEmailContaining(@Param("keyword") String keyword);

}