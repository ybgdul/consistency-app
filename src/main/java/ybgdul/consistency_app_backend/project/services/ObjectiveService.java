package ybgdul.consistency_app_backend.project.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ybgdul.consistency_app_backend.project.entities.Objective;
import ybgdul.consistency_app_backend.project.repositories.AppUserRepo;
import ybgdul.consistency_app_backend.project.repositories.ObjectivesRepo;
import ybgdul.consistency_app_backend.project.utilities.dto.ObjectiveDto;

@Service
public class ObjectiveService {

    private final ObjectivesRepo objectiveRepo;
    private final AppUserRepo userRepo;

    public ObjectiveService(ObjectivesRepo objectiveRepo, AppUserRepo userRepo) { 
        this.objectiveRepo = objectiveRepo;
        this.userRepo = userRepo;
    }
    
    @Caching(evict = { 
        @CacheEvict(value="history", key="#id"),
        @CacheEvict(value="objective", key="#id")
    })
    @Transactional
    public ObjectiveDto addObjective(Long id, ObjectiveDto body) { 

        Objective add = new Objective();

        add.setFrequency(body.frequency());
        add.setText(body.text());
        add.setEntries(new ArrayList<>());
        add.setUser(userRepo.getReferenceById(id));

        objectiveRepo.save(add);

        return new ObjectiveDto(
            add.getText(),
            add.getFrequency(),
            add.getId()
        );
    }

    @Cacheable(value="objective", key="#id")
    @Transactional(readOnly=true)
    public List<ObjectiveDto> getObjectives(Long id) { 
        return objectiveRepo.findByUserId(id).stream().map(
            obj -> {
                return new ObjectiveDto(
                    obj.getText(),
                    obj.getFrequency(),
                    obj.getId()
                );
            }
        ).toList();
    }
}
