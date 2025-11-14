package com.example.demo.model;

import java.util.List;

public class UserDetails{

    private int age;
    private double budget;
    private List<String> occasion;
    private List<String> relationship;
    private List<String> description;
    private List<String> gift_type;

    // GETTERS & SETTERS
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }

    public List<String> getOccasion() { return occasion; }
    public void setOccasion(List<String> occasion) { this.occasion = occasion; }

    public List<String> getRelationship() { return relationship; }
    public void setRelationship(List<String> relationship) { this.relationship = relationship; }

    public List<String> getDescription() { return description; }
    public void setDescription(List<String> description) { this.description = description; }

    public List<String> getGift_type() { return gift_type; }
    public void setGift_type(List<String> gift_type) { this.gift_type = gift_type; }
}
