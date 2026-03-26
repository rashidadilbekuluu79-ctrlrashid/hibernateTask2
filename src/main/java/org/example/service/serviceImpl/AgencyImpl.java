package org.example.service.serviceImpl;

import org.example.entity.Agency;
import org.example.repository.AgencyRepository;
import org.example.repository.repositoryImpl.AgencyRepositoryImpl;
import org.example.service.AgencyService;

import java.util.List;

public class AgencyImpl implements AgencyService {
    private final AgencyRepository agencyRepository = new AgencyRepositoryImpl();
    @Override
    public String saveAgency(Agency agency) {
        return agencyRepository.saveAgency(agency);
    }

    @Override
    public List<Agency> getAllAgency() {
        return agencyRepository.getAllAgency();
    }

    @Override
    public Agency getByAgencyId(Long id) {
        return agencyRepository.getByAgencyId(id);
    }

    @Override
    public String updateAgency(Long id, Agency agency) {
        return agencyRepository.updateAgency(id,agency);
    }

    @Override
    public String deleteAgency(Long id) {
        return agencyRepository.deleteAgency(id);
    }
}
