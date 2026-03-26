package org.example.service.serviceImpl;

import org.example.entity.RentInfo;
import org.example.repository.RentInfoRepository;
import org.example.repository.repositoryImpl.RentInfoRepositoryImpl;
import org.example.service.RentInfoService;

import java.time.LocalDate;
import java.util.List;

public class RentInfoServiceImpl implements RentInfoService {
    private final RentInfoRepository rentInfoRepository = new RentInfoRepositoryImpl();
    @Override
    public List<RentInfo> getRentInfoByCheckOutDates(LocalDate startDate, LocalDate endDate) {
        return rentInfoRepository.getRentInfoByCheckOutDates(startDate, endDate);
    }

    @Override
    public Long countRentedHousesByAgencyOnCurrentDate(Long agencyId) {
        return rentInfoRepository.countRentedHousesByAgencyOnCurrentDate(agencyId);
    }
}
