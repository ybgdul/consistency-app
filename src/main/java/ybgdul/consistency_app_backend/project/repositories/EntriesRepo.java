package ybgdul.consistency_app_backend.project.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ybgdul.consistency_app_backend.project.entities.Entries;
import ybgdul.consistency_app_backend.project.entities.Objective;

public interface EntriesRepo extends JpaRepository<Entries, Long> {

    List<Entries> findByObjectiveInAndDate(List<Objective> objective, LocalDate date);

    List<Entries> findByObjective(Objective objective);

    @Query(value="SELECT a FROM entries a WHERE a.objective_id IN (:ids)", nativeQuery=true)
    List<Entries> findByManyObjectiveIds(@Param("ids") List<Long> ids);
}
