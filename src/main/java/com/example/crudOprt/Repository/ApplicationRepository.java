package com.example.crudOprt.Repository;

import com.example.crudOprt.Entity.ApplicationUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ApplicationRepository extends JpaRepository<ApplicationUser , Long> {
    Optional<ApplicationUser> findByUsername(String username);
}
