package org.example.service.serviceImpl;

import org.example.entity.Address;
import org.example.entity.Agency;
import org.example.repository.AddressRepository;
import org.example.repository.repositoryImpl.AddressRepositoryImpl;
import org.example.service.AddressService;

import java.util.List;
import java.util.Map;

public class AddressServiceImpl implements AddressService {
    private final AddressRepository addressRepository = new AddressRepositoryImpl();
    @Override
    public List<Address> getAllAddress() {
        return addressRepository.getAllAddress();
    }

    @Override
    public Address getByAddressId(Long id) {
        return addressRepository.getByAddressId(id);
    }

    @Override
    public String updateAddress(Long id, Address newAddress) {
        return addressRepository.updateAddress(id,newAddress);
    }

    @Override
    public List<Address> getAllAddressAndAgency() {
        return addressRepository.getAllAddressAndAgency();
    }

    @Override
    public Long countAgenciesByCity(String city) {
        return addressRepository.countAgenciesByCity(city);
    }

    @Override
    public Map<String, List<Agency>> groupByRegion() {
        return addressRepository.groupByRegion();
    }
}
