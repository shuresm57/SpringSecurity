package com.example.springsecurity.util;

import com.example.springsecurity.model.Customer;
import com.example.springsecurity.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {

    /*private final CustomerRepository customerRepository;

    public DataLoader(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) {
        Customer customer = new Customer("test@example.com", "password123", "ADMIN");
        customerRepository.save(customer);
        System.out.println("Customer saved: " + customer.getEmail());
    }*/
}
