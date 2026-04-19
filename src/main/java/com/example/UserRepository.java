package com.example.smart_erp;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Ye method humne khud likha hai taaki hum Login ke waqt
    // username se student ya teacher ko dhund sakein.
    Optional<User> findByUsername(String username);
}