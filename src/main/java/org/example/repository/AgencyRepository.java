package org.example.repository;

import org.example.entity.Agency;

import java.util.List;

public interface AgencyRepository {
    String saveAgency (Agency agency);

    List<Agency> getAllAgency ();

    Agency getByAgencyId (Long id);

    String updateAgency (Long id, Agency agency);

    String deleteAgency (Long id);



}
