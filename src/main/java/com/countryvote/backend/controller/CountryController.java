package com.countryvote.backend.controller;

import com.countryvote.backend.dto.CountryResponse;
import com.countryvote.backend.service.CountryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
@CrossOrigin(origins = "*", methods = {RequestMethod.GET})
public class CountryController {
    
    private final CountryService countryService;
    
    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }
    
    @GetMapping
    public ResponseEntity<List<CountryResponse>> getCountries() {
        try {
            List<CountryResponse> countries = countryService.getTargetCountries();
            return ResponseEntity.ok(countries);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Country Vote Backend is running!");
    }
}