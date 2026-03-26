package org.example.repository;

import org.example.entity.House;

import java.time.LocalDate;
import java.util.List;

public interface HouseRepository {
    String saveHouse(Long ownerId,House house);

    List<House> getAllHouse();

    House getByHouseId(Long id);

    String updateHouse(Long id,House house);

    String deleteHouse(Long id);

    List<House> getHousesByAgency(Long agencyId);

    List<House> getHousesByOwner(Long ownerId);

    List<House> getHousesByCheckInDates(LocalDate startDate, LocalDate endDate);
}
