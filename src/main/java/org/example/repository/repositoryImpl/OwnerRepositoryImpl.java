package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.Agency;
import org.example.entity.House;
import org.example.entity.Owner;
import org.example.entity.RentInfo;
import org.example.repository.OwnerRepository;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class OwnerRepositoryImpl implements OwnerRepository {
    @Override
    public String saveOwner(Owner owner) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            if (calculateAge(owner.getDateOfBirth())<18) {
                throw new RuntimeException("Возраст должен быть больше 18ти! ");
            }
            entityManager.persist(owner);
            entityManager.getTransaction().commit();
            return "Успешно добавлено !";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<Owner> getAllOwner() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            List<Owner> owners = entityManager.createQuery("SELECT o FROM Owner as o", Owner.class).getResultList();
           if (owners.isEmpty()) {
               throw new RuntimeException("Ошибка не найден владельцы!");
           }
            entityManager.getTransaction().commit();
            return owners;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public Owner getByOwnerId(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try{
            entityManager.getTransaction().begin();
            Owner owner = entityManager.find(Owner.class, id);
            if (owner == null) {
                throw new RuntimeException("Ошибка не найден владелец!");
            }
            entityManager.getTransaction().commit();
            return owner;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String updateOwner(Long id, Owner owner) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Owner newOwner = entityManager.find(Owner.class, id);
            if (newOwner == null) {
                throw new RuntimeException("Ошибка не найден владелец!");
            }
            newOwner.setFirstName(owner.getFirstName());
            newOwner.setLastName(owner.getLastName());
            newOwner.setEmail(owner.getEmail());
            newOwner.setDateOfBirth(owner.getDateOfBirth());
            newOwner.setGender(owner.getGender());
            entityManager.merge(newOwner);
            entityManager.getTransaction().commit();
            return "Успешно обновлено!";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String deleteOwner(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Owner owner = entityManager.find(Owner.class, id);
            if (owner == null) {
                throw new RuntimeException("Ошибка не найден владелец!");
            }

            List<RentInfo> rentInfos = entityManager.createQuery("SELECT r FROM RentInfo as r WHERE r.house.owner.id=:id AND r.checkOut >:now",RentInfo.class)
                    .setParameter("id",id).setParameter("now",LocalDate.now()).getResultList();

            if (!rentInfos.isEmpty()) {
                throw new RuntimeException("Нельзя удалить владельца у него есть орендательи! ");
            }
            entityManager.createQuery("DELETE FROM RentInfo as r WHERE r.house.owner.id=:id").setParameter("id",id).executeUpdate();

            entityManager.remove(owner);
            entityManager.getTransaction().commit();
            return "Успешно удалено! ";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String saveOwnerWithHouse(Owner owner, House house) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        if (calculateAge(owner.getDateOfBirth())<18) {
            throw new RuntimeException("Возраст должен быть больше 18ти! ");
        }
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(owner);

            house.setOwner(owner);
            entityManager.persist(house);
            entityManager.getTransaction().commit();
            return "Успешно добавлено!";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }



    @Override
    public String assignOwnerToAgency(Long ownerId, Long agencyId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Owner owner = entityManager.find(Owner.class,ownerId);
            Agency agency = entityManager.find(Agency.class,agencyId);
            if (owner == null || agency == null) {
                throw new RuntimeException("Не найдено владелец или агенство!");
            }
            owner.getAgencies().add(agency);
            agency.getOwners().add(owner);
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
    public List<Owner> getOwnerByAgencyId(Long agencyId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            List<Owner> owners = entityManager.createQuery("SELECT o FROM Owner o JOIN o.agencies a WHERE a.id=:agencyId", Owner.class).setParameter("agencyId",agencyId).getResultList();
            entityManager.getTransaction().commit();
            return owners;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }

    }
    @Override
    public void printOwnerNamesAndAges() {
        EntityManager em = HibernateConfig.getEntityManager();
        List<Owner> owners = em.createQuery("SELECT o FROM Owner o", Owner.class).getResultList();
        owners.forEach(o -> {
            System.out.println("Name: " + o.getFirstName() + ", Age: " + calculateAge(o.getDateOfBirth()));
        });
        em.close();
    }


    private int calculateAge(LocalDate birthDate) {
        if (birthDate == null) return 0;
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
}
