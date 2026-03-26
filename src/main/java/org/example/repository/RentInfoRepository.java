package org.example.repository;

import org.example.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public interface RentInfoRepository {
    List<RentInfo> getRentInfoByCheckOutDates(LocalDate startDate, LocalDate endDate);

    Long countRentedHousesByAgencyOnCurrentDate(Long agencyId);
}
