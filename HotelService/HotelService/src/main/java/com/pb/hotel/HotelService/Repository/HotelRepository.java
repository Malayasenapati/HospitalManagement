package com.pb.hotel.HotelService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pb.hotel.HotelService.Entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

}