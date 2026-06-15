package ybgdul.consistency_app_backend.project.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ybgdul.consistency_app_backend.project.entities.Entries;
import ybgdul.consistency_app_backend.project.entities.Objective;
import ybgdul.consistency_app_backend.project.exceptions.DateMismatchException;
import ybgdul.consistency_app_backend.project.repositories.EntriesRepo;
import ybgdul.consistency_app_backend.project.repositories.ObjectivesRepo;
import ybgdul.consistency_app_backend.project.utilities.FrequencyMapper;
import ybgdul.consistency_app_backend.project.utilities.dto.EntryDto;

@Service
public class EntriesService {

    private final EntriesRepo entryRepo;
    private final ObjectivesRepo objectiveRepo;

    public EntriesService(EntriesRepo entryRepo, ObjectivesRepo objectiveRepo) { 
        this.entryRepo = entryRepo;
        this.objectiveRepo = objectiveRepo;
    }

    @Cacheable(value="entry", key="#date")
    @Transactional(readOnly=true)
    public List<EntryDto> getEntries(List<EntryDto> body, LocalDate date) { 
        List<Objective> objectives = body.stream().map(
            obj -> { 
                return objectiveRepo.getReferenceById(obj.objective_id());
            }
        ).toList();

        return entryRepo.findByObjectiveInAndDate(objectives, date).stream().map(
            entry -> new EntryDto(entry.getDate(), entry.isDone(), entry.getObjective().getId())
        ).toList();
        
    }
        
    @Caching(evict = { 
        @CacheEvict(value="history", key="#id"),
        @CacheEvict(value="entry")
    })
    @Transactional
    public EntryDto modifyOrCreateEntry(EntryDto body, String frequency, Long id) { 

        if(!validateDate(body.date())) throw new DateMismatchException("Not current date");
        if(!FrequencyMapper.validate(frequency, body.date())) throw new DateMismatchException("Wrong frequency for the date");
        Entries foundEntry = entryRepo.findById(body.objective_id()).orElse(null);

        if(foundEntry == null) { 
            foundEntry = new Entries();
            foundEntry.setDate(LocalDate.now());
            foundEntry.setDone(body.done());
            foundEntry.setObjective(
                objectiveRepo.getReferenceById(body.objective_id())
            );
        } else { 
            foundEntry.setDone(body.done());
        }

        return new EntryDto(
            foundEntry.getDate(),
            foundEntry.isDone(),
            body.objective_id()
            //foundEntry.getId()
        );
    }

    private boolean validateDate(LocalDate date) { 
        return date.equals(LocalDate.now());
    }
}
