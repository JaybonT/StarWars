package net.galaxy.starwars.repository;

import net.galaxy.starwars.entity.People;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeopleRepository extends JpaRepository<People, Long> {

}
