package ybgdul.consistency_app_backend.project.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ybgdul.consistency_app_backend.project.entities.AppUser;

public interface AppUserRepo extends JpaRepository<AppUser, Long>{
    
    Optional<AppUser> findByEmail(String email);
}
