package net.galaxy.starwars.service;

import net.galaxy.starwars.client.SwapiClient;
import net.galaxy.starwars.dto.PeopleDto;
import net.galaxy.starwars.mapper.PeopleMapper;
import net.galaxy.starwars.repository.PeopleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for Star Wars people management.
 * Orchestrates data flow: swapi.info to PostgreSQL to REST API.
 */
@Service
public class PeopleService {

    private static final Logger log = LoggerFactory.getLogger(PeopleService.class);

    private final SwapiClient swapiClient;
    private final PeopleRepository peopleRepository;
    private final PeopleMapper peopleMapper;

    public PeopleService(SwapiClient swapiClient,
                         PeopleRepository peopleRepository,
                         PeopleMapper peopleMapper) {
        this.swapiClient = swapiClient;
        this.peopleRepository = peopleRepository;
        this.peopleMapper = peopleMapper;
    }

    /**
     * Imports all 82 Star Wars characters from swapi.info into PostgreSQL.
     * Fetches 9 pages (10 people/page), maps DTO→Entity, saves in transaction.
     *
     * @return success message with total imported count
     * @throws RuntimeException if API call, mapping, or database save fails
     */
    @Transactional
    public String importAllPeople() {
        try {
            int page = 1;
            int totalImported = 0;

            while (true) {
                log.info("Fetching page {} from swapi.info", page);

                List<PeopleDto> peopleDtos = swapiClient.getPeoplePage(page);
                if (peopleDtos == null || peopleDtos.isEmpty()) {
                    log.info("No more pages, stopping at page {}", page);
                    break;
                }

                var people = peopleDtos.stream()
                        .map(peopleMapper::mapToPeople)
                        .filter(p -> p != null)
                        .toList();

                log.info("Saving {} people from page {}", people.size(), page);
                peopleRepository.saveAll(people);
                totalImported += people.size();

                page++;
                if (page > 9) {
                    log.info("Reached max pages (9), import complete");
                    break;
                }
            }

            log.info("Import completed successfully: {} total people", totalImported);
            return "Imported " + totalImported + " people successfully";

        } catch (Exception e) {
            log.error("Import failed", e);
            throw new RuntimeException("Failed to import people: " + e.getMessage(), e);
        }
    }

    /**
     * Retrieves all people from PostgreSQL as DTOs for REST API.
     *
     * @return list of all stored people.
     */
    public List<PeopleDto> getAllPeople() {
        return peopleRepository.findAll().stream()
                .map(peopleMapper::mapToPeopleDto)
                .toList();
    }

    /**
     * Gets total count of people stored in PostgreSQL.
     *
     * @return current row count in people table
     */
    public long getCount() {
        return peopleRepository.count();
    }
}
