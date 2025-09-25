package com.NextGenDB.rating.services;

import com.NextGenDB.rating.entities.Rating;

import java.util.List;

public interface RatingService {

    //create
    Rating create (Rating rating);

    // Get all ratings
    List<Rating> getAllRatings();

    // Get ratings by User ID
    List<Rating> getRatingsByUserId(String userId);

    // Get ratings by Hotel ID
    List<Rating> getRatingsByHotelId(String hotelId);

}
