package ybgdul.consistency_app_backend.project.services;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ybgdul.consistency_app_backend.project.entities.AppUser;
import ybgdul.consistency_app_backend.project.repositories.AppUserRepo;
import ybgdul.consistency_app_backend.project.utilities.dto.AppUserDto;

@Service
public class AppUserService {

    private final AppUserRepo userRepo;

    public AppUserService(AppUserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Cacheable(value="user", key="#id")
    @Transactional(readOnly=true)
    public AppUserDto getUser(Long id) { 
        AppUser user = userRepo.findById(id).orElseThrow(() -> {throw new NullPointerException("No user found");});
        return new AppUserDto(
            user.getEmail(),
            user.getName()
        );
    }

    @CacheEvict(value="user", key="#id")
    @Transactional
    public AppUserDto updateUser(Long id, AppUserDto body) { 

        AppUser user = userRepo.findById(id).orElseThrow();

        user.setName(body.name());

        return new AppUserDto(body.email(), user.getName());
    }
}
