package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.HibernateConfig;
import org.example.entity.House;
import org.example.entity.Owner;
import org.example.entity.RentInfo;
import org.example.repository.HouseRepository;

import java.time.LocalDate;
import java.util.List;

public class HouseRepositoryImpl implements HouseRepository {
    @Override
    public String saveHouse(Long ownerId, House house) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            Owner o = entityManager.find(Owner.class, ownerId);
            if (o == null) {
                throw new RuntimeException("Ошибка: Владелец не найден!");
            }
            house.setOwner(o);
            entityManager.persist(house);
            entityManager.getTransaction().commit();
            return "Успешно добавлено дом и привязан к владельцу! ";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<House> getAllHouse() {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            List<House> houses = entityManager.createQuery("SELECT h FROM House h",House.class).getResultList();
            entityManager.getTransaction().commit();
            return houses;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public House getByHouseId(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            House house = entityManager.find(House.class, id);
            entityManager.getTransaction().commit();
            return house;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String updateHouse(Long id, House newHouse) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            House house = entityManager.find(House.class, id);
            house.setHouseType(newHouse.getHouseType());
            house.setDescription(newHouse.getDescription());
            house.setPrice(newHouse.getPrice());
            house.setRating(newHouse.getRating());
            house.setRoom(newHouse.getRoom());
            house.setFurniture(newHouse.isFurniture());
            entityManager.merge(house);
            entityManager.getTransaction().begin();
            return "Успешно обновлено дом! ";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public String deleteHouse(Long id) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            House house = entityManager.find(House.class, id);
            if (house == null) throw new RuntimeException("Дом не найден");
            List<RentInfo> rentInfos = entityManager.createQuery("SELECT r FROM RentInfo as r WHERE r.house.owner.id=:id AND r.checkOut >:now",RentInfo.class)
                    .setParameter("id",id).setParameter("now",LocalDate.now()).getResultList();

            if (!rentInfos.isEmpty()) {
                throw new RuntimeException("Нельзя удалить дом: есть активные арендаторы!");
            }
            entityManager.createQuery("DELETE FROM RentInfo as r WHERE r.house.owner.id=:id").setParameter("id",id).executeUpdate();

            entityManager.remove(house);
            entityManager.getTransaction().commit();
            return "Успешно удалено дом и его адрес!";
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<House> getHousesByAgency(Long agencyId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            List<House> houses = entityManager.createQuery("SELECT h FROM House h JOIN h.owner.agencies a WHERE a.id=:agencyId", House.class).
                    setParameter("agencyId",agencyId).getResultList();
            entityManager.getTransaction().commit();
            return houses;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<House> getHousesByOwner(Long ownerId) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            entityManager.getTransaction().begin();
            List<House> houses = entityManager.createQuery("SELECT h FROM House h JOIN h.owner o WHERE o.id=:ownerId", House.class)
                    .setParameter("ownerId",ownerId).getResultList();
            entityManager.getTransaction().commit();
            return houses;
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw new RuntimeException(e);
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<House> getHousesByCheckInDates(LocalDate startDate, LocalDate endDate) {
        EntityManager entityManager = HibernateConfig.getEntityManager();
        try {
            return entityManager.createQuery("SELECT DISTINCT r.house FROM RentInfo r WHERE r.checkIn BETWEEN :startDate and :endDate", House.class)
                    .setParameter("startDate",startDate).setParameter("endDate",endDate).getResultList();
        }finally {
            entityManager.close();
        }
    }
}
