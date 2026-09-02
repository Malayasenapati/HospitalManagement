package com.pb.hotel.HotelService.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pb.hotel.HotelService.Entity.Hotel;
import com.pb.hotel.HotelService.Service.HotelService;


@RestController
@RequestMapping("/hotels")
public class HotelController {

    @Autowired
    private HotelService service;

    @PostMapping
    public Hotel saveHotel(@RequestBody Hotel hotel) {
        return service.saveHotel(hotel);
    }

    @GetMapping
    public List<Hotel> getAllHotels() {
        return service.getAllHotels();
    }

    @GetMapping("/{hotelId}")
    public Hotel getHotel(@PathVariable Long hotelId) {
        return service.getHotel(hotelId);
    }

    @PutMapping("/{hotelId}")
    public Hotel updateHotel(@PathVariable Long hotelId,
                             @RequestBody Hotel hotel) {

        return service.updateHotel(hotelId, hotel);
    }

    
    @DeleteMapping("/{hotelId}")
    public String deleteHotel(@PathVariable Long hotelId) {
        return service.deleteHotel(hotelId);
    }
}
