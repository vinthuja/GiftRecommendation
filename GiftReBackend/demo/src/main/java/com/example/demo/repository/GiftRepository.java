
package com.example.demo.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Gift;

@Repository
public interface GiftRepository extends MongoRepository<Gift, String> {

    List<Gift> findByNameContainingIgnoreCase(String name);

    List<Gift> findByKeywordsIn(List<String> keywords);

    List<Gift> findByOccasionIn(List<String> occasion);

    List<Gift> findByRelationshipIn(List<String> relationship);
        // Price filter
    List<Gift> findByPriceLessThanEqual(double price);

      List<Gift> findByAgeGroup(String ageGroup);
}

