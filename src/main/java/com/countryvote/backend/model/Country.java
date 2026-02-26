package com.countryvote.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Country {
    
    @JsonProperty("name")
    private Name name;
    
    @JsonProperty("capital")
    private String[] capital;
    
    @JsonProperty("region")
    private String region;
    
    @JsonProperty("subregion")
    private String subregion;
    
    // Constructores
    public Country() {}
    
    public Country(Name name, String[] capital, String region, String subregion) {
        this.name = name;
        this.capital = capital;
        this.region = region;
        this.subregion = subregion;
    }
    
    // Getters y Setters
    public Name getName() {
        return name;
    }
    
    public void setName(Name name) {
        this.name = name;
    }
    
    public String[] getCapital() {
        return capital;
    }
    
    public void setCapital(String[] capital) {
        this.capital = capital;
    }
    
    public String getRegion() {
        return region;
    }
    
    public void setRegion(String region) {
        this.region = region;
    }
    
    public String getSubregion() {
        return subregion;
    }
    
    public void setSubregion(String subregion) {
        this.subregion = subregion;
    }
    
    // Clase interna para el nombre del país
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Name {
        @JsonProperty("common")
        private String common;
        
        @JsonProperty("official")
        private String official;
        
        public Name() {}
        
        public Name(String common, String official) {
            this.common = common;
            this.official = official;
        }
        
        public String getCommon() {
            return common;
        }
        
        public void setCommon(String common) {
            this.common = common;
        }
        
        public String getOfficial() {
            return official;
        }
        
        public void setOfficial(String official) {
            this.official = official;
        }
    }
}