
package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "gifts")
public class Gift {

    @Id
    private String id;
    private String name;
    private String imageUrl;    // ✅ newly included
    private double price;
    private List<String> occasion;
    private List<String> relationship;
    private String ageGroup;
    private double score;
    private List<String> keywords;

    // GETTERS & SETTERS
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public List<String> getOccasion() { return occasion; }
    public void setOccasion(List<String> occasion) { this.occasion = occasion; }

    public List<String> getRelationship() { return relationship; }
    public void setRelationship(List<String> relationship) { this.relationship = relationship; }

    public String getAgeGroup() { return ageGroup; }
    public void setAgeGroup(String ageGroup) { this.ageGroup = ageGroup; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public List<String> getKeywords() { return keywords; }
    public void setKeywords(List<String> keywords) { this.keywords = keywords; }


}
