package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.example.config.HibernateConfig;
import org.example.entity.Address;
import org.example.entity.Agency;
import org.example.repository.AddressRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AddressRepositoryImpl implements AddressRepository {
    @Override
    public List<Address> getAllAddress() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            List<Address> query = entityManager.createQuery("SELECT a FROM Address as a",Address.class).getResultList();
            if (query == null) {
                throw new RuntimeException("ошибка не найден адрес ");
            }
            entityManager.getTransaction().commit();
            return query;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public Address getByAddressId(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Address address = entityManager.find(Address.class, id);
            if (address == null) {
                throw new RuntimeException("ошибка не найден адрес по id "+id);
            }
            entityManager.getTransaction().commit();
            return address;
        }catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String updateAddress(Long id, Address newAddress) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Address address = entityManager.find(Address.class, id);
            if (address == null) {
                throw new RuntimeException("ошибка не найден адрес по id "+id);
            }
            address.setCity(newAddress.getCity());
            address.setStreet(newAddress.getStreet());
            address.setRegion(newAddress.getRegion());
            Address merge = entityManager.merge(address);
            entityManager.getTransaction().commit();
            return merge + "Успешно обновлено";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<Address> getAllAddressAndAgency() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            List<Address> query = entityManager.createQuery("SELECT a FROM Address as a LEFT JOIN FETCH a.agency",Address.class).getResultList();
            if (query == null) {
                throw new RuntimeException("ошибка не найден адрес ");
            }
            entityManager.getTransaction().commit();
            return query;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public Long countAgenciesByCity(String city) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Long count = entityManager.createQuery(
                            "SELECT count(a) FROM Agency a WHERE a.address.city = :city", Long.class)
                    .setParameter("city", city).getSingleResult();
            entityManager.getTransaction().commit();
            return count;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public Map<String, List<Agency>> groupByRegion() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            List<Agency> agencies = entityManager.createQuery("SELECT a FROM Agency as a JOIN FETCH a.address", Agency.class).getResultList();
            if (agencies == null) {
                throw new RuntimeException("ошибка не найден адрес ");
            }
            entityManager.getTransaction().commit();
            return agencies.stream()
                    .collect(Collectors.groupingBy(
                            agency -> agency.getAddress().getRegion()));

        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }
}
