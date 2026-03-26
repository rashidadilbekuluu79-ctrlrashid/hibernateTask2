package org.example.service.serviceImpl;

import org.example.entity.House;
import org.example.entity.Owner;
import org.example.repository.OwnerRepository;
import org.example.repository.repositoryImpl.OwnerRepositoryImpl;
import org.example.service.OwnerService;

import java.util.List;

public class OwnerServiceImpl implements OwnerService {
    private final OwnerRepository ownerRepository = new OwnerRepositoryImpl();
    @Override
    public String saveOwner(Owner owner) {
        return ownerRepository.saveOwner(owner);
    }

    @Override
    public List<Owner> getAllOwner() {
        return ownerRepository.getAllOwner();
    }

    @Override
    public Owner getByOwnerId(Long id) {
        return ownerRepository.getByOwnerId(id);
    }

    @Override
    public String updateOwner(Long id, Owner owner) {
        return ownerRepository.updateOwner(id, owner);
    }

    @Override
    public String deleteOwner(Long id) {
        return ownerRepository.deleteOwner(id);
    }

    @Override
    public String saveOwnerWithHouse(Owner owner, House house) {
        return ownerRepository.saveOwnerWithHouse(owner, house);
    }

    @Override
    public List<Owner> getOwnerByAgencyId(Long agencyId) {
        return ownerRepository.getOwnerByAgencyId(agencyId);
    }

    @Override
    public String assignOwnerToAgency(Long ownerId, Long agencyId) {
        return ownerRepository.assignOwnerToAgency(ownerId, agencyId);
    }

    @Override
    public void printOwnerNamesAndAges() {
        ownerRepository.printOwnerNamesAndAges();
    }
}
