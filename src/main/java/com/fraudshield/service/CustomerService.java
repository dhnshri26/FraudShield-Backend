
package com.fraudshield.service;

import java.util.List;
import java.util.Optional;

import com.fraudshield.entity.Customer;

public interface CustomerService {

    Customer createCustomer(Customer customer);

    List<Customer> getAllCustomers();

    Optional<Customer> getCustomerById(Long id);

    Customer updateCustomer(Long id, Customer customer);

    void deleteCustomer(Long id);
}
