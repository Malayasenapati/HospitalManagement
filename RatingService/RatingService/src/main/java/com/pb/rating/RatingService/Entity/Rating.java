package com.pb.rating.RatingService.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "rating")
public class Rating {

    @Id
    private Long ratingId;
    
    private String feedback;
    
    private Long userid;
    
    private Long hotelId;

}