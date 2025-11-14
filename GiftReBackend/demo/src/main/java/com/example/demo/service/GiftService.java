package com.example.demo.service;

import com.example.demo.model.Gift;
import com.example.demo.model.UserDetails;
import com.example.demo.repository.GiftRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class GiftService {

    private final GiftRepository giftRepository;

    public GiftService(GiftRepository giftRepository) {
        this.giftRepository = giftRepository;
    }

    // Get All Gifts
    public List<Gift> getAllGifts() {
        return giftRepository.findAll();
    }

    // Search by name or keywords
    public List<Gift> searchGifts(String query) {
        List<Gift> resultByName = giftRepository.findByNameContainingIgnoreCase(query);
        List<String> keyword = Collections.singletonList(query.toLowerCase());
        List<Gift> resultByKeyword = giftRepository.findByKeywordsIn(keyword);

        Set<Gift> result = new HashSet<>();
        result.addAll(resultByName);
        result.addAll(resultByKeyword);

        return new ArrayList<>(result);
    }

     // Recommendation logic
    public List<Gift> recommend(UserDetails user) {
        List<Gift> allGifts = giftRepository.findAll();
        List<Gift> recommendations = new ArrayList<>();

        for (Gift gift : allGifts) {
            int matchCount = 0;

            // 1️⃣ Age group
            if (gift.getAgeGroup() != null && gift.getAgeGroup().contains(user.getAge() + "")) {
                matchCount++;
            }

            // 2️⃣ Occasion match
            for (String occ : user.getOccasion()) {
                if (gift.getOccasion().contains(occ)) matchCount++;
            }

            // 3️⃣ Relationship match
            for (String rel : user.getRelationship()) {
                if (gift.getRelationship().contains(rel)) matchCount++;
            }

            // 4️⃣ Description / keywords match
            for (String desc : user.getDescription()) {
                if (gift.getKeywords().contains(desc)) matchCount++;
            }

            // 5️⃣ Price / budget check
            if (user.getBudget() >= gift.getPrice()) matchCount++;

            // ✅ If 2 or more matches, include gift
            if (matchCount >= 2) {
                recommendations.add(gift);
            }
        }

        // Optional: sort by score
        recommendations.sort((g1, g2) -> Double.compare(g2.getScore(), g1.getScore()));

        return recommendations;
    }
/*
    // Update rating
    public Gift updateScore(String giftId, double newRating) {
        Gift gift = giftRepository.findById(giftId).orElseThrow();
        if (gift != null) {
           
             gift.setScore((gift.getScore() + newRating) / 2);
            return giftRepository.save(gift);
        }
        else{
             throw new NoSuchElementException("Gift not found with id: " + giftId);
        }
    }
    */
     // Update rating
    public void rateGift(String giftId, double rating) {
        Gift gift = giftRepository.findById(giftId).orElse(null);
        if (gift != null) {
            // simple average formula
            double newScore = (gift.getScore() + rating) / 2;
            gift.setScore(newScore);
            giftRepository.save(gift);
        }
    }

}
    // Recommendation logic
    /*public List<Gift> recommend(String ageGroup, List<String> occasion, List<String> relationship, double maxPrice, List<String> keywords) {

        List<Gift> allGifts = giftRepository.findAll();

        return allGifts.stream().filter(g ->
                (g.getAgeGroup().equalsIgnoreCase(ageGroup)) &&
                (g.getPrice() <= maxPrice) &&
                (!Collections.disjoint(g.getOccasion(), occasion)) &&
                (!Collections.disjoint(g.getRelationship(), relationship)) &&
                (!Collections.disjoint(g.getKeywords(), keywords))
        ).sorted(Comparator.comparingDouble(Gift::getScore).reversed())
         .collect(Collectors.toList());
    }

    // Update score after feedback
    public Gift updateScore(String giftId, double newRating) {
        Gift gift = giftRepository.findById(giftId).orElseThrow();
        gift.setScore((gift.getScore() + newRating) / 2);
        return giftRepository.save(gift);
    }*/


/*
package com.example.demo.service;

import com.example.demo.model.Giftdetails;
import com.example.demo.model.UserDetails;
import com.example.demo.repository.GiftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class GiftService {

    @Autowired
    private GiftRepository giftRepository;

    public List<Giftdetails> recommendGifts(UserDetails user) {

        List<Giftdetails> allGifts = giftRepository.findAll();

        return allGifts.stream()
                .filter(g -> g.getPrice() <= user.getBudget())
                .filter(g -> g.getOccasion().stream()
                        .anyMatch(o -> user.getOccasion().contains(o)))
                .filter(g -> g.getRelationship().stream()
                        .anyMatch(r -> user.getRelationship().contains(r)))
                .sorted(Comparator.comparingDouble(Giftdetails::getScore).reversed())
                .limit(6)
                .toList();
    }

    public Giftdetails addGift(Giftdetails gift) {
        return giftRepository.save(gift);
    }

    public void updateGiftScore(String giftId, double rating) {
        Giftdetails gift = giftRepository.findById(giftId).orElse(null);
        if (gift != null) {
            gift.setScore((gift.getScore() + rating) / 2);
            giftRepository.save(gift);
        }
    }
}*/
