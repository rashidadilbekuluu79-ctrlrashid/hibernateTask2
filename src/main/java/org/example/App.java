package org.example;

import org.example.entity.*;
import org.example.repository.*;
import org.example.repository.repositoryImpl.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {

        // Инициализация всех репозиториев
        AddressRepository addressRepo = new AddressRepositoryImpl();
        AgencyRepository agencyRepo = new AgencyRepositoryImpl();
        CustomerRepository customerRepo = new CustomerRepositoryImpl();
        OwnerRepository ownerRepo = new OwnerRepositoryImpl();
        HouseRepository houseRepo = new HouseRepositoryImpl();
        RentInfoRepository rentInfoRepo = new RentInfoRepositoryImpl();

        System.out.println("Тестовый стенд запущен. Раскомментируйте нужный блок для проверки.");

        // =====================================================================
        // ЧАСТЬ 1: ADDRESS
        // =====================================================================
        /*
        System.out.println("--- ТЕСТ: ADDRESS ---");

        // Получить все адреса с агентствами (JOIN FETCH)
        // List<Address> addresses = addressRepo.getAllAddressAndAgency();
        // addresses.forEach(a -> System.out.println(a.getStreet() + " | Agency: " + a.getAgency()));

        // Подсчет агентств в городе
        // Long count = addressRepo.countAgenciesByCity("Бишкек");
        // System.out.println("Количество агентств в Бишкеке: " + count);

        // Группировка по регионам
        // Map<String, List<Agency>> grouped = addressRepo.groupByRegion();
        // grouped.forEach((region, agencies) -> System.out.println(region + ": " + agencies.size() + " агентств"));
        */


        // =====================================================================
        // ЧАСТЬ 2: AGENCY
        // =====================================================================
        /*
        System.out.println("--- ТЕСТ: AGENCY ---");

        // Создание агентства (Пример)
        // Agency newAgency = new Agency();
        // newAgency.setName("Elite Real Estate");
        // newAgency.setPhoneNumber("+996555123456");
        // System.out.println(agencyRepo.saveAgency(newAgency));

        // Удаление агентства
        // System.out.println(agencyRepo.deleteAgency(1L));
        */


        // =====================================================================
        // ЧАСТЬ 3: CUSTOMER
        // =====================================================================
        /*
        System.out.println("--- ТЕСТ: CUSTOMER ---");

        // 1. Простое создание клиента
        // Customer c1 = new Customer("Иван", "Иванов", "ivan@mail.com", LocalDate.of(1995, 5, 20), Gender.MALE, "KG", FamilyStatus.SINGLE);
        // System.out.println(customerRepo.saveCustomer(c1));

        // 2. Создание клиента сразу с арендой
        // Customer c2 = new Customer("Анна", "Смирнова", "anna@mail.com", LocalDate.of(2000, 1, 10), Gender.FEMALE, "RU", FamilyStatus.MARRIED);
        // customerRepo.saveCustomerWithRent(c2, 1L, 1L, LocalDate.of(2026, 4, 1), LocalDate.of(2026, 4, 15));

        // 3. Аренда для существующего клиента
        // System.out.println(customerRepo.saveCustomerWithRent(1L, 1L, 2L, LocalDate.now(), LocalDate.now().plusDays(5)));

        // 4. Умное удаление клиента (проверит даты аренды)
        // System.out.println(customerRepo.deleteCustomer(1L));
        */


        // =====================================================================
        // ЧАСТЬ 4: OWNER
        // =====================================================================
        /*
        System.out.println("--- ТЕСТ: OWNER ---");

        // 1. Создание владельца (проверка на 18 лет)
        // Owner o1 = new Owner("Азамат", "Азаматов", "azamat@mail.com", LocalDate.of(1980, 10, 5), Gender.MALE);
        // System.out.println(ownerRepo.saveOwner(o1));

        // 2. Создание владельца вместе с домом
        // House h1 = new House(HouseType.APARTMENT, new BigDecimal("50000.0"), 4.5, "Уютная квартира", 2, true);
        // ownerRepo.saveOwnerWithHouse(o1, h1);

        // 3. Назначить владельца в агентство
        // System.out.println(ownerRepo.assignOwnerToAgency(1L, 1L));

        // 4. Вывести имена и возраст всех владельцев
        // ownerRepo.printOwnerNamesAndAges();

        // 5. Умное удаление владельца (проверит активные аренды в его домах)
        // System.out.println(ownerRepo.deleteOwner(1L));
        */


        // =====================================================================
        // ЧАСТЬ 5: HOUSE
        // =====================================================================
        /*
        System.out.println("--- ТЕСТ: HOUSE ---");

        // 1. Дома по региону
        // houseRepo.getHousesByRegion("Чуй").forEach(h -> System.out.println(h.getDescription()));

        // 2. Дома по агентству
        // houseRepo.getHousesByAgency(1L).forEach(h -> System.out.println(h.getDescription()));

        // 3. Дома по владельцу
        // houseRepo.getHousesByOwner(1L).forEach(h -> System.out.println(h.getDescription()));

        // 4. Дома по дате заезда (Check-In)
        // LocalDate start = LocalDate.of(2026, 3, 1);
        // LocalDate end = LocalDate.of(2026, 3, 31);
        // houseRepo.getHousesByCheckInDates(start, end).forEach(h -> System.out.println("Сдан дом ID: " + h.getId()));

        // 5. Умное удаление дома
        // System.out.println(houseRepo.deleteHouse(1L));
        */


        // =====================================================================
        // ЧАСТЬ 6: RENT INFO
        // =====================================================================
        /*
        System.out.println("--- ТЕСТ: RENT INFO ---");

        // 1. Получить аренды по датам выезда (Check-Out)
        // LocalDate startOut = LocalDate.of(2026, 4, 1);
        // LocalDate endOut = LocalDate.of(2026, 4, 30);
        // rentInfoRepo.getRentInfoByCheckOutDates(startOut, endOut).forEach(r ->
        //     System.out.println("Выезд из дома " + r.getHouse().getId() + " назначен на " + r.getCheckOut()));

        // 2. Количество сданных домов агентства на СЕГОДНЯ
        // Long activeRents = rentInfoRepo.countRentedHousesByAgencyOnCurrentDate(1L);
        // System.out.println("У агентства ID 1 сейчас активно сдано домов: " + activeRents);
        */
    }
}