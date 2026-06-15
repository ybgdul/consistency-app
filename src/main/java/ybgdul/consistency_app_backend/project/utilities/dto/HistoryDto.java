package ybgdul.consistency_app_backend.project.utilities.dto;

import java.util.List;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HistoryDto {
    private List<EntryDto> entries;
    private Map<Long, String> objectiveMap;

    public HistoryDto(List<EntryDto> entries, Map<Long, String> objectiveMap) { 
        this.entries = entries;
        this.objectiveMap = objectiveMap;
    }
}
