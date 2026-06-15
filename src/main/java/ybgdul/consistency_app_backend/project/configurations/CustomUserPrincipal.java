package ybgdul.consistency_app_backend.project.configurations;

import java.util.Collection;
import java.util.Map;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.oidc.OidcIdToken;
import org.springframework.security.oauth2.core.oidc.OidcUserInfo;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import ybgdul.consistency_app_backend.project.entities.AppUser;

public class CustomUserPrincipal implements OidcUser {

    private final AppUser user;
    private final OidcUser oidcUser;

    public CustomUserPrincipal(AppUser user, OidcUser oidcUser) {
        this.user = user;
        this.oidcUser = oidcUser;
    }

    public AppUser getUser() {
        return user;
    }

    @Override
    public Map<String, Object> getClaims() {
        return oidcUser.getClaims();
    }

    @Override
    public OidcUserInfo getUserInfo() {
        return oidcUser.getUserInfo();
    }

    @Override
    public OidcIdToken getIdToken() {
        return oidcUser.getIdToken();
    }

    @Override
    public Map<String, Object> getAttributes() {
        return oidcUser.getAttributes();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return oidcUser.getAuthorities();
    }

    @Override
    public String getName() {
        return user.getEmail();
    }
}