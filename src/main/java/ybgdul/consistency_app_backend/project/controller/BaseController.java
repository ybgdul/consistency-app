package ybgdul.consistency_app_backend.project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import ybgdul.consistency_app_backend.project.utilities.implementations.Oauth2CurrentUser;


@RestController
public class BaseController {
    
    private final Oauth2CurrentUser currentUser;

    public BaseController(Oauth2CurrentUser currentUser) { 
        this.currentUser = currentUser;
    }

    @GetMapping("/")
    public String home() {
        return currentUser.getEmail() + "<- this means authentication is working";
    }
        
}
