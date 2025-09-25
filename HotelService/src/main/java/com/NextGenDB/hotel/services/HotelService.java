package com.NextGenDB.hotel.services;

import com.NextGenDB.hotel.entites.Hotel;

import java.util.List;

public interface HotelService {

    //create
    Hotel create(Hotel hotel);

    //Get all
    List<Hotel> getAll();

    //Get Single
    Hotel get(String id);

}
