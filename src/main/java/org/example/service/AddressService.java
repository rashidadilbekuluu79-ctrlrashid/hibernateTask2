package org.example.service;

import org.example.entity.Address;
import org.example.entity.Agency;

import java.util.List;
import java.util.Map;

public interface AddressService {
    List<Address> getAllAddress();

    Address getByAddressId(Long id);

    String updateAddress(Long id,Address newAddress);

    List<Address> getAllAddressAndAgency();

    Long countAgenciesByCity(String city);

    Map<String, List<Agency>> groupByRegion();
}
