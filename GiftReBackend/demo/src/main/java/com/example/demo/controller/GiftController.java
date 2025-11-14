package com.example.demo.controller;

import com.example.demo.model.Gift;
import com.example.demo.model.UserDetails;
import com.example.demo.service.GiftService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.Map;

@RestController
@RequestMapping("/api/gifts")
@CrossOrigin("*")
public class GiftController {

    private final GiftService giftService;

    public GiftController(GiftService giftService) {
        this.giftService = giftService;
    }

    @GetMapping("/all")
    public List<Gift> getAllGifts() {
        return giftService.getAllGifts();
    }

    @GetMapping("/search")
    public List<Gift> searchGifts(@RequestParam String query) {
        return giftService.searchGifts(query);
    }

     // Recommendation endpoint
    @PostMapping("/recommend")
    public List<Gift> recommend(@RequestBody UserDetails user) {
        return giftService.recommend(user);
    }

    // Rating endpoint
    @PostMapping("/rate")
    public String rateGift(@RequestBody Map<String, Object> data) {
        String giftId = (String) data.get("giftId");
        double rating = Double.parseDouble(data.get("rating").toString());
        giftService.rateGift(giftId, rating);
        return "Rating saved!";
    }
    /*
    @PostMapping("/recommend")
    public List<Gift> recommend(@RequestBody RecommendationRequest request) {
        return recommendations.recommend(
                request.getAgeGroup(),
                request.getOccasion(),
                request.getRelationship(),
                request.getMaxPrice(),
                request.getKeywords()
        );
    }

    @PostMapping("/rate/{id}")
    public Gift updateScore(@PathVariable String id, @RequestParam double rating) {
        return giftService.updateScore(id, rating);
    }*/
}

/*
package com.example.demo.controller;

import com.example.demo.model.Gift;
import com.example.demo.model.UserDetails;
import com.example.demo.service.GiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gifts")
public class GiftController{

    @Autowired
    private GiftService giftService;

    @PostMapping("/recommend")
    public List<Gift> recommendGifts(@RequestBody UserDetails userDetails) {
        return giftService.recommendGifts(userDetails);
    }

    @PostMapping("/add")
    public Gift addGift(@RequestBody Gift gift) {
        return giftService.addGift(gift);
    }

    @PostMapping("/rate/{giftId}")
    public String rateGift(@PathVariable String giftId, @RequestParam double rating) {
        giftService.updateGiftScore(giftId, rating);
        return "✅ Rating Updated";
    }

       // 4️⃣ Optional: View all gifts
    @GetMapping("/gifts")
    public List<Gift> getAllGifts() {
        return giftService.getAllGifts();
    }
}
*/
