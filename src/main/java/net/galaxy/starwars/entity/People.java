package net.galaxy.starwars.entity;

import jakarta.persistence.*;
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
@Entity
@Table(name = "people")
public class People {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer height;
    private Integer mass;

    @Column(name = "hair_color")
    private String hairColor;

    @Column(name = "skin_color")
    private String skinColor;

    @Column(name = "eye_color")
    private String eyeColor;

    @Column(name = "birth_year")
    private String birthYear;

    private String gender;

    @Column(name = "homeworld_url")
    private String homeworldUrl;

    @ElementCollection
    @Column(name = "film_url")
    private List<String> filmUrls;

    @ElementCollection
    @Column(name = "species_url")
    private List<String> speciesUrls;

    @ElementCollection
    @Column(name = "vehicle_url")
    private List<String> vehicleUrls;

    @ElementCollection
    @Column(name = "starship_url")
    private List<String> starshipUrls;

    private Instant created;
    private Instant edited;

    @Column(name = "swapi_url")
    private String swapiUrl;
}
