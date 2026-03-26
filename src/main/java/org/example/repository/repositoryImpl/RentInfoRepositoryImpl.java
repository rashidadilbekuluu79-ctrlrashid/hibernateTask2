package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.RentInfo;
import org.example.repository.RentInfoRepository;

import java.time.LocalDate;
import java.util.List;

public class RentInfoRepositoryImpl implements RentInfoRepository {
    @Override
    public List<RentInfo> getRentInfoByCheckOutDates(LocalDate startDate, LocalDate endDate) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            return entityManager.createQuery("SELECT r FROM RentInfo r WHERE r.checkIn BETWEEN :startDate AND :endDate",RentInfo.class)
                    .setParameter("startDate",startDate).setParameter("endDate",endDate).getResultList();

        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public Long countRentedHousesByAgencyOnCurrentDate(Long agencyId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            return entityManager.createQuery("SELECT count(r) FROM RentInfo r JOIN r.agency a WHERE a.id=:agencyId AND :today BETWEEN r.checkIn AND r.checkOut",Long.class)
                    .setParameter("today",LocalDate.now()).setParameter("agencyId",agencyId).getSingleResult();
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }
}
