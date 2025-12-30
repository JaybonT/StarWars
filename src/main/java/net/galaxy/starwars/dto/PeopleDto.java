package net.galaxy.starwars.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PeopleDto {
    private Long id;
    private String name;


    private String height;
    private String mass;

    @JsonProperty("hair_color")
    private String hairColor;

    @JsonProperty("skin_color")
    private String skinColor;

    @JsonProperty("eye_color")
    private String eyeColor;

    @JsonProperty("birth_year")
    private String birthYear;

    private String gender;

    @JsonProperty("homeworld")
    private String homeworldUrl;


    private List<String> films;
    private List<String> species;
    private List<String> vehicles;
    private List<String> starships;

    private String url;

    private String created;
    private String edited;
}
