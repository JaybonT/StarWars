package net.galaxy.starwars.mapper;

import net.galaxy.starwars.dto.PeopleDto;
import net.galaxy.starwars.entity.People;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;


/**
 * Mapper between {@link PeopleDto} and {@link People}.
 * Handles type conversions: String to Integer, String to Instant, SWAPI field name to entity fields.
 */
@Component
public class PeopleMapper {

    public PeopleDto mapToPeopleDto(People people) {
        if (people == null) return null;

        return new PeopleDto(
                people.getId(),
                people.getName(),
                people.getHeight() != null ? people.getHeight().toString() : null,
                people.getMass() != null ? people.getMass().toString() : null,
                people.getHairColor(),
                people.getSkinColor(),
                people.getEyeColor(),
                people.getBirthYear(),
                people.getGender(),
                people.getHomeworldUrl(),
                people.getFilmUrls(),
                people.getSpeciesUrls(),
                people.getVehicleUrls(),
                people.getStarshipUrls(),
                people.getCreated() != null ? people.getCreated().toString() : null,
                people.getEdited() != null ? people.getEdited().toString() : null,
                people.getSwapiUrl()
        );
    }

    public People mapToPeople(PeopleDto peopleDto) {
        if (peopleDto == null) return null;

        return new People(
                null,
                peopleDto.getName(),
                parseInteger(peopleDto.getHeight()),
                parseInteger(peopleDto.getMass()),
                peopleDto.getHairColor(),
                peopleDto.getSkinColor(),
                peopleDto.getEyeColor(),
                peopleDto.getBirthYear(),
                peopleDto.getGender(),
                peopleDto.getHomeworldUrl(),
                peopleDto.getFilms(),
                peopleDto.getSpecies(),
                peopleDto.getVehicles(),
                peopleDto.getStarships(),
                parseInstant(peopleDto.getCreated()),
                parseInstant(peopleDto.getEdited()),
                peopleDto.getUrl()
        );
    }

    private static Integer parseInteger(String value) {
        if (value == null || "unknown".equals(value)) return null;
        try {
            String clean = value.replaceAll("[^0-9]", "");
            return clean.isEmpty() ? null : Integer.parseInt(clean);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Instant parseInstant(String isoString) {
        if (isoString == null) return null;
        try {
            return Instant.parse(isoString);
        } catch (Exception e) {
            return null;
        }
    }
}
