package net.galaxy.starwars.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    private static final String SWAPI_BASE_URL = "https://swapi.info/api";

    @Bean
    public RestClient restClient() {
        return RestClient.builder()
                .baseUrl(SWAPI_BASE_URL)
                .build();
    }
}


