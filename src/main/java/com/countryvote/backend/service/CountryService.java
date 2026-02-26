package com.countryvote.backend.service;

import com.countryvote.backend.dto.CountryResponse;
import com.countryvote.backend.model.Country;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CountryService {
    
    private final WebClient webClient;
    private final Random random = new Random();
    private final Set<String> targetCountries = Set.of(
            "Chile", "Brazil", "Uruguay", "Argentina", "Colombia",
            "Germany", "France", "Mexico", "Canada", "Spain"
    );
    
    public CountryService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("https://restcountries.com")
                .build();
    }
    
    public List<CountryResponse> getTargetCountries() {
        try {
            Country[] countries = webClient
                    .get()
                    .uri("/v3.1/all?fields=name,capital,region,subregion")
                    .retrieve()
                    .bodyToMono(Country[].class)
                    .block();
            
            if (countries == null) {
                return List.of();
            }
            
            return Arrays.stream(countries)
                    .filter(country -> country.getName() != null && 
                            targetCountries.contains(country.getName().getCommon()))
                    .map(this::mapToCountryResponse)
                    .sorted(Comparator.comparing(CountryResponse::getVotes).reversed())
                    .collect(Collectors.toList());
            
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener países: " + e.getMessage(), e);
        }
    }
    
    private CountryResponse mapToCountryResponse(Country country) {
        String capitalName = "";
        if (country.getCapital() != null && country.getCapital().length > 0) {
            capitalName = country.getCapital()[0];
        }
        
        // Generar número aleatorio entre 0 y 1000
        int randomVotes = random.nextInt(1001);
        
        return new CountryResponse(
                country.getName().getCommon(),
                capitalName,
                country.getRegion(),
                country.getSubregion(),
                randomVotes
        );
    }
}