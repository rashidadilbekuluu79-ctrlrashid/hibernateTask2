package org.example.service;

import org.example.entity.Agency;

import java.util.List;

public interface AgencyService {
    String saveAgency (Agency agency);

    List<Agency> getAllAgency ();

    Agency getByAgencyId (Long id);

    String updateAgency (Long id, Agency agency);

    String deleteAgency (Long id);
}
