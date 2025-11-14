package com.example.demo.controller;

import lombok.Data;
import java.util.List;

@Data
public class RecommendationRequest {
    private String ageGroup;
    private List<String> occasion;
    private List<String> relationship;
    private double maxPrice;
    private List<String> keywords;

    public String getAgeGroup() {
        return ageGroup;
    }
    public List<String> getOccasion() {
        return occasion;
    }
    public List<String> getRelationship() {
        return relationship;
    }
    public double getMaxPrice() {
        return maxPrice;
    }
    public List<String> getKeywords() {
        return keywords;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }
    public void setOccasion(List<String> occasion) {
        this.occasion = occasion;
    }
    public void setRelationship(List<String> relationship) {
        this.relationship = relationship;
    }
    public void setMaxPrice(double maxPrice) {
        this.maxPrice = maxPrice;

    }
    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }

    
}

