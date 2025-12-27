package net.galaxy.starwars.dto;



import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PeopleDto {
    private Long id;
    private String name;
    private Integer height;
    private Integer mass;
    private String hairColor;
    private String skinColor;
    private String eyeColor;
    private String birthYear;
    private String gender;
    private String homeworldUrl;

    private List<String> filmUrls;
    private List<String> speciesUrls;
    private List<String> vehicleUrls;
    private List<String> starshipUrls;

    private Instant created;
    private Instant edited;

    private String swapiUrl;
}
