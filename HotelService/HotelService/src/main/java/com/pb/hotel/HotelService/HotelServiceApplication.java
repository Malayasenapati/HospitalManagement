package com.pb.hotel.HotelService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.pb.hotel.HotelService.Entity.Hotel;
import com.pb.hotel.HotelService.Repository.HotelRepository;

@SpringBootApplication
public class HotelServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotelServiceApplication.class, args);
	}


}
