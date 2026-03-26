package org.example.repository;

import org.example.entity.House;
import org.example.entity.Owner;

import java.util.List;

public interface OwnerRepository {
    String saveOwner(Owner owner);

    List<Owner> getAllOwner();

    Owner getByOwnerId(Long id);

    String updateOwner(Long id, Owner owner);

    String deleteOwner(Long id);

    String saveOwnerWithHouse(Owner owner, House house);

    List<Owner> getOwnerByAgencyId(Long agencyId);

    String assignOwnerToAgency(Long ownerId,Long agencyId);

    void printOwnerNamesAndAges();
}