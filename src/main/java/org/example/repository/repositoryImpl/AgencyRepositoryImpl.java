package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.example.config.HibernateConfig;
import org.example.entity.Agency;
import org.example.repository.AgencyRepository;

import java.util.ArrayList;
import java.util.List;

public class AgencyRepositoryImpl implements AgencyRepository {

    @Override
    public String saveAgency(Agency agency) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        if (agency.getPhoneNumber() == null || !agency.getPhoneNumber().startsWith("+996") || agency.getPhoneNumber().length() != 13) {
            throw new IllegalArgumentException("Номер телефона должен начинаться с +996 и содержать 13 символов");
        } else if (agency.getAddress() == null) {
            throw new RuntimeException("Адрес обизателень к зополнени! и не извесное ошибка! ");
        }
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(agency);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            entityManager.close();
        }
        return "Успешно добавлено!";
    }

    @Override
    public List<Agency> getAllAgency() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Query query = entityManager.createQuery("SELECT a FROM Agency as a ");
            List<Agency> agencies = query.getResultList();
            entityManager.getTransaction().commit();
            return agencies;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public Agency getByAgencyId(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Agency agency = entityManager.find(Agency.class,id);
            entityManager.getTransaction().commit();
            return agency;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public String updateAgency(Long id, Agency agency) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Agency newAgency = entityManager.find(Agency.class,id);
            if (newAgency == null) {
                throw new RuntimeException("Agency с id " + id + " не найдена");
            }
            newAgency.setName(agency.getName());
            newAgency.setPhoneNumber(agency.getPhoneNumber());
            newAgency.setAddress(agency.getAddress());
            newAgency.setOwners(agency.getOwners());
            newAgency.setRentInfos(agency.getRentInfos());
            entityManager.merge(newAgency);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);

        }finally {
            entityManager.close();
        }
        return "Успешно обновлено!";
    }

    @Override
    public String deleteAgency(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Agency agency = entityManager.find(Agency.class,id);
            if (agency == null) {
                throw new RuntimeException("ошибка не найден агенства по id "+id);
            }
            entityManager.remove(agency);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
        return "Успешно удалено!";

    }
}
