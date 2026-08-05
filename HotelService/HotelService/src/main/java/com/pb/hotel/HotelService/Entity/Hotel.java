package com.pb.hotel.HotelService.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "hotel")
public class Hotel {

    @Id
    private Long hotelId;

    private String hotelName;

}
