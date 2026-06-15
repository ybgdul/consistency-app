package ybgdul.consistency_app_backend.project.services;

import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import ybgdul.consistency_app_backend.project.configurations.CustomUserPrincipal;
import ybgdul.consistency_app_backend.project.entities.AppUser;
import ybgdul.consistency_app_backend.project.repositories.AppUserRepo;

@Service
public class Oauth2Service extends OidcUserService {
    
    final private AppUserRepo repo;

    public Oauth2Service(AppUserRepo repo) { 
        this.repo = repo;
    }

    @Override
    public OidcUser loadUser(OidcUserRequest request) throws OAuth2AuthenticationException { 
        OidcUser oidcUser = super.loadUser(request);

        String email = oidcUser.getAttribute("email");

        if (email == null) {
            throw new OAuth2AuthenticationException("Email not found from OAuth2 provider");
        }

       AppUser user = repo.findByEmail(email)
        .orElseGet(() -> repo.save(new AppUser(email)));

        System.out.println("Saved the user!!!!");

        return new CustomUserPrincipal(user, oidcUser);
    }
}
