package net.galaxy.starwars.dto;

import lombok.Data;
import java.util.List;

@Data
public class PeopleResponse {
    private int count;
    private String next;
    private String previous;
    private List<PeopleDto> results;
}
