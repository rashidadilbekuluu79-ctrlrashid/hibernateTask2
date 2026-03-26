package org.example.service;

import org.example.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public interface RentInfoService {
    List<RentInfo> getRentInfoByCheckOutDates(LocalDate startDate, LocalDate endDate);

    Long countRentedHousesByAgencyOnCurrentDate(Long agencyId);
}
