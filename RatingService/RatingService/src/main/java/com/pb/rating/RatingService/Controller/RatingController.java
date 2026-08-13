package com.pb.rating.RatingService.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pb.rating.RatingService.DTO.RatingDTO;
import com.pb.rating.RatingService.Entity.Rating;
import com.pb.rating.RatingService.Service.RatingService;


@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService service;

    @PostMapping
    public Rating saveRating(@RequestBody RatingDTO rating) {
        return service.saveRating(rating);
    }

    @GetMapping
    public List<Rating> getAllRatings() {
        return service.getAllRatings();
    }

    @GetMapping("/{ratingId}")
    public Rating getRating(@PathVariable Long ratingId) {
        return service.getRating(ratingId);
    }

    @PutMapping("/{ratingId}")
    public Rating updateRating(@PathVariable Long ratingId,
                               @RequestBody Rating rating) {

        return service.updateRating(ratingId, rating);
    }

    @DeleteMapping("/{ratingId}")
    public String deleteRating(@PathVariable Long ratingId) {

        return service.deleteRating(ratingId);
    }
}
