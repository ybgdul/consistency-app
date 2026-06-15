package ybgdul.consistency_app_backend.project.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ybgdul.consistency_app_backend.project.entities.Objective;   

public interface ObjectivesRepo extends JpaRepository<Objective, Long> {

    List<Objective> findByUserId(Long userId);

    
}
