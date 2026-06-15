package ybgdul.consistency_app_backend.project.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ybgdul.consistency_app_backend.project.entities.Objective;
import ybgdul.consistency_app_backend.project.repositories.EntriesRepo;
import ybgdul.consistency_app_backend.project.repositories.ObjectivesRepo;
import ybgdul.consistency_app_backend.project.utilities.dto.EntryDto;
import ybgdul.consistency_app_backend.project.utilities.dto.HistoryDto;

@Service
public class StatsService {

    private final ObjectivesRepo objectiveRepo;
    private final EntriesRepo entryRepo;

    public StatsService(ObjectivesRepo objectiveRepo, EntriesRepo entryRepo) { 
        this.objectiveRepo = objectiveRepo;
        this.entryRepo = entryRepo;
    }

    @Transactional(readOnly=true)
    @Cacheable(value="history", key="#id")
    public HistoryDto createHistory(Long id) { 

        List<Objective> objectives = objectiveRepo.findByUserId(id); 
        HashMap<Long, String> map = new HashMap<>();
        List<Long> objectiveIds = new ArrayList<>();

        for(Objective x : objectives) {
            map.put(x.getId(), x.getText());
            objectiveIds.add(x.getId());
        }
        if(objectiveIds.isEmpty()) return new HistoryDto(List.of(), map); 

        List<EntryDto> entryDto = entryRepo.findByManyObjectiveIds(objectiveIds).stream().map(
            obj -> new EntryDto(obj.getDate(), obj.isDone(), obj.getObjective().getId())).toList();

        return new HistoryDto(entryDto, map);
    }
}
