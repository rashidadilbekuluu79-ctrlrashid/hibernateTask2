package org.example.service.serviceImpl;

import org.example.entity.Customer;
import org.example.repository.CustomerRepository;
import org.example.repository.repositoryImpl.CustomerRepositoryImpl;
import org.example.service.CustomerService;

import java.time.LocalDate;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository = new CustomerRepositoryImpl();
    @Override
    public String saveCustomer(Customer customer) {
        return customerRepository.saveCustomer(customer);
    }

    @Override
    public List<Customer> getAllCustomer() {
        return customerRepository.getAllCustomer();
    }

    @Override
    public Customer getByCustomer(Long id) {
        return customerRepository.getByCustomer(id);
    }

    @Override
    public String updateCustomer(Long id, Customer customer) {
        return customerRepository.updateCustomer(id,customer);
    }

    @Override
    public String deleteCustomer(Long id) {
        return customerRepository.deleteCustomer(id);
    }

    @Override
    public void saveCustomerWithRent(Customer customer, Long agencyId, Long houseId, LocalDate checkIn, LocalDate checkOut) {
        customerRepository.saveCustomerWithRent(customer,agencyId,houseId,checkIn,checkOut);
    }

    @Override
    public String saveCustomerWithRent(Long customerId, Long agencyId, Long houseId, LocalDate checkIn, LocalDate checkOut) {
        return customerRepository.saveCustomerWithRent(customerId,agencyId,houseId,checkIn,checkOut);
    }
}
