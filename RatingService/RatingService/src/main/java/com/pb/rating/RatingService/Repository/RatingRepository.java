package com.pb.rating.RatingService.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.pb.rating.RatingService.DTO.RatingDTO;
import com.pb.rating.RatingService.Entity.Rating;


public interface RatingRepository extends JpaRepository<Rating, Long> {

		
}
