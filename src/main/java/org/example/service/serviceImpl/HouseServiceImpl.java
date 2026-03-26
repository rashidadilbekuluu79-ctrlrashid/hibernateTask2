package org.example.service.serviceImpl;

import org.example.entity.House;
import org.example.repository.HouseRepository;
import org.example.repository.repositoryImpl.HouseRepositoryImpl;
import org.example.service.HouseService;

import java.time.LocalDate;
import java.util.List;

public class HouseServiceImpl implements HouseService {
    private final HouseRepository houseRepository = new HouseRepositoryImpl();
    @Override
    public String saveHouse(Long ownerId, House house) {
        return houseRepository.saveHouse(ownerId,house);
    }

    @Override
    public List<House> getAllHouse() {
        return houseRepository.getAllHouse();
    }

    @Override
    public House getByHouseId(Long id) {
        return houseRepository.getByHouseId(id);
    }

    @Override
    public String updateHouse(Long id, House house) {
        return houseRepository.updateHouse(id, house);
    }

    @Override
    public String deleteHouse(Long id) {
        return houseRepository.deleteHouse(id);
    }

    @Override
    public List<House> getHousesByAgency(Long agencyId) {
        return houseRepository.getHousesByAgency(agencyId);
    }

    @Override
    public List<House> getHousesByOwner(Long ownerId) {
        return houseRepository.getHousesByOwner(ownerId);
    }

    @Override
    public List<House> getHousesByCheckInDates(LocalDate startDate, LocalDate endDate) {
        return houseRepository.getHousesByCheckInDates(startDate, endDate);
    }
}
