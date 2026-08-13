package com.pb.rating.RatingService.DTO;

import lombok.Data;

@Data
public class RatingDTO {
	
	 	private Long ratingId;
	    
	    private String feedback;
	    
	    private Long userid;
	    
	    private Long hotelId;
}
