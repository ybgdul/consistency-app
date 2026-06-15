package ybgdul.consistency_app_backend.project.utilities;

import java.time.DayOfWeek;
import java.time.LocalDate;

import ybgdul.consistency_app_backend.project.exceptions.InvalidDataException;

public class FrequencyMapper {
    
    static public boolean validate(String frequency, LocalDate date) { 
        if(frequency == null || frequency.length() < 7 || date == null) { throw new InvalidDataException("the date or frequency are invalid"); }
        
        DayOfWeek day = date.getDayOfWeek();
        int index = day.getValue() - 1;

        return frequency.charAt(index) == 'Y';
    }
}
