package com.pb.user.User.Service.Fallback;

import org.springframework.stereotype.Component;

import com.pb.user.User.Service.Client.RatingServiceClient;
import com.pb.user.User.Service.DTO.RatingDTO;

@Component
public class RatingServiceFallback implements RatingServiceClient {

	@Override
	public RatingDTO saveRating(RatingDTO rating) {
		System.out.println("Rating Service is not working currently Pls try after sometime");
		return new RatingDTO();
	}

}
