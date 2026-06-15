package ybgdul.consistency_app_backend.project.utilities.implementations;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import ybgdul.consistency_app_backend.project.configurations.CustomUserPrincipal;
import ybgdul.consistency_app_backend.project.utilities.interfaces.CurrentUser;

@Component
public class Oauth2CurrentUser implements CurrentUser{
    
    private CustomUserPrincipal principal() { 
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        return (CustomUserPrincipal) auth.getPrincipal();
    }

    @Override
    public Long getId() { 

        return principal().getUser().getId();
    }

    @Override
    public String getEmail() {
        return principal().getUser().getEmail();
     }

    @Override 
    public String getName() { 
        return principal().getUser().getName();
    }
}
