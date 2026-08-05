package com.pb.hotel.HotelService.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pb.hotel.HotelService.Entity.Hotel;
import com.pb.hotel.HotelService.Repository.HotelRepository;


@Service
public class HotelService {

    @Autowired
    private HotelRepository repository;

    public Hotel saveHotel(Hotel hotel) {
        return repository.save(hotel);
    }

    public List<Hotel> getAllHotels() {
        return repository.findAll();
    }

    public Hotel getHotel(Long hotelId) {
        return repository.findById(hotelId).orElse(null);
    }

    public Hotel updateHotel(Long hotelId, Hotel hotel) {

        Hotel dbHotel = repository.findById(hotelId).orElse(null);

        if (dbHotel != null) {
            dbHotel.setHotelName(hotel.getHotelName());
            return repository.save(dbHotel);
        }

        return null;
    }

    public String deleteHotel(Long hotelId) {

        repository.deleteById(hotelId);

        return "Hotel Deleted Successfully";
    }
}
