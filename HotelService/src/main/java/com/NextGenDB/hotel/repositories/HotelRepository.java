package com.NextGenDB.hotel.repositories;

import com.NextGenDB.hotel.entites.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel,String> {

}