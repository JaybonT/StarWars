package net.galaxy.starwars.mapper;

import net.galaxy.starwars.dto.PeopleDto;
import net.galaxy.starwars.entity.People;

public class PeopleMapper {

    public static PeopleDto convertEntityToDto(People people) {
        PeopleDto peopleDto = new PeopleDto();
        peopleDto.setId(people.getId());


        return peopleDto;
    }

}
