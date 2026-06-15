package ybgdul.consistency_app_backend.project.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.SecurityFilterChain;

import ybgdul.consistency_app_backend.project.services.Oauth2Service;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final Oauth2Service service;

    public SecurityConfig(Oauth2Service service) { 
        this.service= service;
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
            .oauth2Login(oauth -> oauth
                .userInfoEndpoint(user -> user.oidcUserService(service))
                .successHandler((request, response, authentication) -> {

                    OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();

                    System.out.println("logged in, attributes: " + oauthUser.getAttributes());

                    System.out.println(authentication.getPrincipal().getClass());

                    response.sendRedirect("/");
                })
            );

        return http.build();
    }
}
