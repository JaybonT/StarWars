package net.galaxy.starwars.controller;


import net.galaxy.starwars.service.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PeopleController {

    @Autowired
    private PeopleService peopleService;

    @GetMapping("/getpeopleinfo")
    public ResponseEntity<String> getPeopleInfo(){
        return ResponseEntity.ok(peopleService.getPeopleInfo());
    }
}
