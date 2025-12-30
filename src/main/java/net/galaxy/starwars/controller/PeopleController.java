package net.galaxy.starwars.controller;

import net.galaxy.starwars.dto.PeopleDto;
import net.galaxy.starwars.service.PeopleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PeopleController {

    private final PeopleService peopleService;

    public PeopleController(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    @PostMapping("/import")
    public ResponseEntity<String> importPeople() {
        String result = peopleService.importAllPeople();
        return ResponseEntity.ok(result);
    }

    @GetMapping
    public ResponseEntity<List<PeopleDto>> getAllPeople() {
        return ResponseEntity.ok(peopleService.getAllPeople());
    }

    /**
     * Returns total count of people stored in PostgreSQL.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> getCount() {
        return ResponseEntity.ok(peopleService.getCount());
    }

}
