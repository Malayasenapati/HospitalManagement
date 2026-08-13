package com.pb.rating.RatingService.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pb.rating.RatingService.DTO.RatingDTO;
import com.pb.rating.RatingService.Entity.Rating;
import com.pb.rating.RatingService.Repository.RatingRepository;


@Service
public class RatingService {

    @Autowired
    private RatingRepository repository;

    public Rating saveRating(Rating rating) {
        return repository.save(rating);
    }
    
    public Rating saveRating(RatingDTO rating) {
    	Rating rate = new Rating();
    	rate.setRatingId(rating.getRatingId());
    	rate.setFeedback(rating.getFeedback());
    	rate.setHotelId(rating.getHotelId());
    	rate.setUserid(rating.getUserid());
    	return repository.save(rate);
    }

    public List<Rating> getAllRatings() {
        return repository.findAll();
    }

    public Rating getRating(Long ratingId) {
        return repository.findById(ratingId).orElse(null);
    }

    public Rating updateRating(Long ratingId, Rating rating) {

        Rating dbRating = repository.findById(ratingId).orElse(null);

        if (dbRating != null) {

            dbRating.setHotelId(rating.getHotelId());

            return repository.save(dbRating);
        }

        return null;
    }

    public String deleteRating(Long ratingId) {

        repository.deleteById(ratingId);

        return "Rating Deleted Successfully";
    }
}
