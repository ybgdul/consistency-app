package ybgdul.consistency_app_backend.project.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ybgdul.consistency_app_backend.project.services.AppUserService;
import ybgdul.consistency_app_backend.project.utilities.dto.AppUserDto;
import ybgdul.consistency_app_backend.project.utilities.implementations.Oauth2CurrentUser;


//mutate personal user data, NOT CREATE NEW USERS NOR CHANGE EMAILS
@RestController
@RequestMapping("/users")
public class UserController {

    private final AppUserService userService;
    private final Oauth2CurrentUser currentUser;

    public UserController(AppUserService userService, Oauth2CurrentUser currentUser) { 
        this.userService = userService;
        this.currentUser = currentUser;
    }

    @GetMapping("/read")
    public AppUserDto getCurrentUser() {
        return userService.getUser(currentUser.getId());
    }

    @PostMapping("/update")
    public ResponseEntity<AppUserDto> updateUser(@RequestBody AppUserDto body) { 

        return ResponseEntity.ok(userService.updateUser(currentUser.getId(), body));
    }
    
}
