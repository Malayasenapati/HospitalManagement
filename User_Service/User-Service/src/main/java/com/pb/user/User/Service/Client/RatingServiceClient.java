package com.pb.user.User.Service.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.pb.user.User.Service.DTO.RatingDTO;
import com.pb.user.User.Service.Fallback.RatingServiceFallback;

@FeignClient(name="RATING-SERVICE",
			fallback = RatingServiceFallback.class)
public interface RatingServiceClient {
	@PostMapping("/ratings")
	public RatingDTO saveRating(@RequestBody RatingDTO rating);
}
