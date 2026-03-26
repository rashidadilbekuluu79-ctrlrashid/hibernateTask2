package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Agency;
import org.example.entity.Customer;
import org.example.entity.House;
import org.example.entity.RentInfo;
import org.example.repository.CustomerRepository;

import java.time.LocalDate;
import java.util.List;

public class CustomerRepositoryImpl implements CustomerRepository {
    @Override
    public String saveCustomer(Customer customer) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(customer);
            entityManager.getTransaction().commit();
            return "Успешно добавлено";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<Customer> getAllCustomer() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            List<Customer> customers = entityManager.createQuery("SELECT c FROM Customer as c ", Customer.class).getResultList();
            if (customers == null) {
                throw new RuntimeException("ошибка не найден клиентов ");
            }
            entityManager.getTransaction().commit();
            return customers;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public Customer getByCustomer(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try{
            entityManager.getTransaction().begin();
            Customer customer = entityManager.find(Customer.class, id);
            if (customer == null) {
                throw new RuntimeException("ошибка не найден клиентов по id "+id);
            }
            entityManager.getTransaction().commit();
            return customer;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String updateCustomer(Long id, Customer customer) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Customer customer1 = entityManager.find(Customer.class, id);
            if (customer1 == null) {
                throw new RuntimeException("ошибка не найден клиентов по id "+id);
            }
            customer1.setFirstName(customer.getFirstName());
            customer1.setLastName(customer.getLastName());
            customer1.setEmail(customer.getEmail());
            customer1.setGender(customer.getGender());
            customer1.setNationality(customer.getNationality());
            customer1.setDateOfBirth(customer.getDateOfBirth());
            customer1.setFamilyStatus(customer.getFamilyStatus());
            entityManager.merge(customer1);
            entityManager.getTransaction().commit();
            return "Успешно обновлено";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String deleteCustomer(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Customer customer = entityManager.find(Customer.class, id);
            if (customer == null) {
                throw new RuntimeException("ошибка не найден клиентов по id "+id);
            }
            List<RentInfo> rentInfos = entityManager.createQuery("SELECT r FROM RentInfo as r WHERE r.customer.id= :id",RentInfo.class).getResultList();
            entityManager.setProperty("id",id);
            if (!rentInfos.isEmpty()){
                for (RentInfo r: rentInfos){
                    if (r.getCheckOut().isAfter(LocalDate.now())) {
                        throw new RuntimeException("Нельзя удалить: есть активная аренда до " + r.getCheckOut());
                    }
                    entityManager.remove(r);
                }
            }
            entityManager.remove(customer);
            entityManager.getTransaction().commit();
            return "Успешно удалено";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public void saveCustomerWithRent(Customer customer, Long agencyId, Long houseId, LocalDate checkIn, LocalDate checkOut) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            House house = entityManager.find(House.class, houseId);
            if (house == null) {
                throw new RuntimeException("ошибка не найден дом ");
            }
            Agency agency = entityManager.find(Agency.class, agencyId);
            if (agency == null) {
                throw new RuntimeException("ошибка не найден агннство ");
            }
            entityManager.persist(customer);
            RentInfo rentInfo = new RentInfo();
            rentInfo.setHouse(house);
            rentInfo.setAgency(agency);
            rentInfo.setCheckIn(checkIn);
            rentInfo.setCheckOut(checkOut);
            rentInfo.setCustomer(customer);
            entityManager.persist(rentInfo);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String saveCustomerWithRent(Long customerId, Long agencyId, Long houseId, LocalDate checkIn, LocalDate checkOut) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            House house = entityManager.find(House.class, houseId);
            if (house == null) {
                throw new RuntimeException("ошибка не найден дом ");
            }
            Agency agency = entityManager.find(Agency.class, agencyId);
            if (agency == null) {
                throw new RuntimeException("ошибка не найден агннство ");
            }
            Customer customer = entityManager.find(Customer.class, customerId);

            RentInfo rentInfo = new RentInfo(checkIn,checkOut,customer,house,agency);
            entityManager.persist(rentInfo);
            entityManager.getTransaction().commit();
            return "Успешно добавлено";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }
}
