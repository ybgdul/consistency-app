package ybgdul.consistency_app_backend.project.utilities.dto;

import java.time.LocalDate;

public record EntryDto(LocalDate date, boolean done, Long objective_id
    //, Long id 
) {
    
}
