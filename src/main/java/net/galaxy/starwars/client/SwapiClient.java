package net.galaxy.starwars.client;

import net.galaxy.starwars.dto.PeopleDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class SwapiClient {

    private final RestClient restClient;

    public SwapiClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<PeopleDto> getPeoplePage(int page) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/people/")
                        .queryParam("page", page)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<PeopleDto>>() {});
    }
}
