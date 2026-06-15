package ybgdul.consistency_app_backend.project.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ybgdul.consistency_app_backend.project.services.StatsService;
import ybgdul.consistency_app_backend.project.utilities.dto.HistoryDto;
import ybgdul.consistency_app_backend.project.utilities.implementations.Oauth2CurrentUser;

@RestController
@RequestMapping("/stats")
public class StatsController {
    
    private final StatsService statsService;
    private final Oauth2CurrentUser currentUser;

    public StatsController(StatsService statsService, Oauth2CurrentUser currentUser) {
        this.statsService = statsService;
        this.currentUser = currentUser;
    }

    @GetMapping("/history")
    public ResponseEntity<HistoryDto> getHistory() { 

        Long id = currentUser.getId();
        
        return ResponseEntity.ok(statsService.createHistory(id));
    }
}
