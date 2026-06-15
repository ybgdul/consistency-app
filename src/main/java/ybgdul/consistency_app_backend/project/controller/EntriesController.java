package ybgdul.consistency_app_backend.project.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ybgdul.consistency_app_backend.project.entities.Objective;
import ybgdul.consistency_app_backend.project.exceptions.NonExistentObjectiveException;
import ybgdul.consistency_app_backend.project.repositories.ObjectivesRepo;
import ybgdul.consistency_app_backend.project.services.EntriesService;
import ybgdul.consistency_app_backend.project.utilities.dto.EntryDto;
import ybgdul.consistency_app_backend.project.utilities.implementations.Oauth2CurrentUser;

@RestController
@RequestMapping("/entries")
public class EntriesController {

    private final ObjectivesRepo objectiveRepo;
    private final EntriesService entryService;
    private final Oauth2CurrentUser currentUser;

    public EntriesController(EntriesService entryService, ObjectivesRepo objectiveRepo, Oauth2CurrentUser currentUser) { 
        this.entryService = entryService;
        this.objectiveRepo = objectiveRepo;
        this.currentUser = currentUser;
    }
    
    @PutMapping("/put")
    public ResponseEntity<EntryDto> putEntry(@Valid @RequestBody EntryDto body) { 
        Objective obj = objectiveRepo.findById(body.objective_id()).orElseThrow(() -> new NonExistentObjectiveException("Objective of this entry doesn't exist"));
        return ResponseEntity.ok(entryService.modifyOrCreateEntry(body, obj.getFrequency(), currentUser.getId()));
    }

    @GetMapping("/get")
    public ResponseEntity<List<EntryDto>> readEntries(@Valid @RequestBody List<EntryDto> body) { 
        if(body.isEmpty()) {throw new NullPointerException("No entries to read");}
        return ResponseEntity.ok(entryService.getEntries(body, body.getFirst().date()));
    }
}
