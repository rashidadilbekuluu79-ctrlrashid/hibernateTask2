package org.example.repository;

import org.example.entity.Customer;

import java.time.LocalDate;
import java.util.List;

public interface CustomerRepository {
    String saveCustomer(Customer customer);

    List<Customer> getAllCustomer();

    Customer getByCustomer(Long id);

    String updateCustomer(Long id, Customer customer);

    String deleteCustomer(Long id);

    void saveCustomerWithRent(Customer customer, Long agencyId, Long houseId, LocalDate checkIn,LocalDate checkOut);

    String saveCustomerWithRent(Long customerId, Long agencyId, Long houseId, LocalDate checkIn,LocalDate checkOut);
}
