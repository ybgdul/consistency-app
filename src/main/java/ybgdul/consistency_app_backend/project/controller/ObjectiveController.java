package ybgdul.consistency_app_backend.project.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ybgdul.consistency_app_backend.project.services.ObjectiveService;
import ybgdul.consistency_app_backend.project.utilities.dto.ObjectiveDto;
import ybgdul.consistency_app_backend.project.utilities.implementations.Oauth2CurrentUser;

@RestController
@RequestMapping("/objectives")
public class ObjectiveController {

    private final Oauth2CurrentUser currentUser;
    private final ObjectiveService objectiveService;

    public ObjectiveController(Oauth2CurrentUser currentUser, ObjectiveService objectiveService) { 
        this.currentUser = currentUser;
        this.objectiveService = objectiveService;
    }
    
    @PostMapping("/create") 
    public ResponseEntity<ObjectiveDto> createObjective(@RequestBody ObjectiveDto body) { 
        Long id = currentUser.getId();

        return ResponseEntity.ok(objectiveService.addObjective(id, body));
    }

    @GetMapping("/list") 
    public ResponseEntity<List<ObjectiveDto>> listObjectives() { 
        Long id = currentUser.getId();

        return ResponseEntity.ok(objectiveService.getObjectives(id));
    }
}
