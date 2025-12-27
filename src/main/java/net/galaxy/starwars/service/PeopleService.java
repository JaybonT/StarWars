package net.galaxy.starwars.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PeopleService {

    @Autowired
    private RestTemplate restTemplate;

    String url = "https://swapi.info/api/people";
    public String getPeopleInfo() {

        return restTemplate.getForObject(url, String.class);
    }

}
