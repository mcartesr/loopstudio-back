package com.countryvote.backend.dto;

public class CountryResponse {
    private String name;
    private String capital;
    private String region;
    private String subregion;
    private Integer votes;
    
    // Constructores
    public CountryResponse() {}
    
    public CountryResponse(String name, String capital, String region, String subregion, Integer votes) {
        this.name = name;
        this.capital = capital;
        this.region = region;
        this.subregion = subregion;
        this.votes = votes;
    }
    
    // Getters y Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCapital() {
        return capital;
    }
    
    public void setCapital(String capital) {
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
    
    public Integer getVotes() {
        return votes;
    }
    
    public void setVotes(Integer votes) {
        this.votes = votes;
    }
}