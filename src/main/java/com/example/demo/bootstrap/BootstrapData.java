package com.example.demo.bootstrap;

import com.example.demo.dao.CartItemRepository;
import com.example.demo.dao.CustomerRepository;
import com.example.demo.dao.DivisionRepository;
import com.example.demo.dao.ExcursionRepository;
import com.example.demo.entities.Customer;
import com.example.demo.entities.Division;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class BootstrapData implements CommandLineRunner {

    @Autowired
    private final CustomerRepository customerRepository;

    @Autowired
    private final CartItemRepository cartItemRepository;

    @Autowired
    private final ExcursionRepository excursionRepository;

    @Autowired
    private final DivisionRepository divisionRepository;

    public BootstrapData(CustomerRepository customerRepository, CartItemRepository cartItemRepository, ExcursionRepository excursionRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.cartItemRepository = cartItemRepository;
        this.excursionRepository = excursionRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Set<Customer> customersToAdd = new HashSet<>(customerRepository.findAll());
        List<String> firstNames = List.of("Customer 1", "Customer 2", "Customer 3", "Customer 4", "Customer 5", "Customer 6");

        while (customersToAdd.size() < 6) {
            String firstName = firstNames.get(customersToAdd.size());
            Customer customer = new Customer();
            customer.setFirstName(firstName);
            customer.setLastName("Last Name");
            customer.setPhone("0000000000");
            customer.setAddress("00 Main St");
            customer.setPostal_code("00000");
            Set<Division> divisions = new HashSet<>(divisionRepository.findAll());

            if (!divisions.isEmpty()) {
                customer.setDivision(divisions.iterator().next());
            }

            customersToAdd.add(customer);
            customerRepository.save(customer);
        }
    }

    public CartItemRepository getCartItemRepository() {
        return cartItemRepository;
    }

    public ExcursionRepository getExcursionRepository() {
        return excursionRepository;
    }
}
