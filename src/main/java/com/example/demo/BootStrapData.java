package com.example.demo;

import com.example.demo.dao.CustomerRepository;
import com.example.demo.dao.DivisionRepository;
import com.example.demo.entities.Customer;
import com.example.demo.entities.Division;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BootStrapData implements CommandLineRunner {
    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    @Autowired
    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        List<Customer> existingCustomers = customerRepository.findAll();
        boolean samplesExist = existingCustomers.stream().anyMatch( c ->
                                ("Bruce".equals(c.getFirstName()) && "Wayne".equals(c.getLastName())) ||
                                ("Clark".equals(c.getFirstName()) && "Kent".equals(c.getLastName())) ||
                                ("Hal".equals(c.getFirstName()) && "Jordan".equals(c.getLastName())) ||
                                ("Diana".equals(c.getFirstName()) && "Prince".equals(c.getLastName())) ||
                                ("Barry".equals(c.getFirstName()) && "Allen".equals(c.getLastName()))
        );

        if (!samplesExist) {
            Division division1 = divisionRepository.findById(2L).orElse(null);
            Division division2 = divisionRepository.findById(5L).orElse(null);
            Division division3 = divisionRepository.findById(9L).orElse(null);

            //Customer #1
            Customer customer1 = new Customer();
            customer1.setFirstName("Bruce");
            customer1.setLastName("Wayne");
            customer1.setAddress("12 Wayne Manor Drive");
            customer1.setPostal_code("12345");
            customer1.setPhone("1231231234");
            customer1.setDivision(division1);
            customerRepository.save(customer1);


            //Customer #2
            Customer customer2 = new Customer();
            customer2.setFirstName("Clark");
            customer2.setLastName("Kent");
            customer2.setAddress("4353 Metropolis Way");
            customer2.setPostal_code("11223");
            customer2.setPhone("4837452837");
            customer2.setDivision(division2);
            customerRepository.save(customer2);

            //Customer #3
            Customer customer3 = new Customer();
            customer3.setFirstName("Hal");
            customer3.setLastName("Jordan");
            customer3.setAddress("APT 23 OA BLVD");
            customer3.setPostal_code("83943");
            customer3.setPhone("1112223333");
            customer3.setDivision(division3);
            customerRepository.save(customer3);

            //Customer #4
            Customer customer4 = new Customer();
            customer4.setFirstName("Diana");
            customer4.setLastName("Prince");
            customer4.setAddress("382 Amazon Drive");
            customer4.setPostal_code("88472");
            customer4.setPhone("9998887777");
            customer4.setDivision(division1);
            customerRepository.save(customer4);

            //Customer #5
            Customer customer5 = new Customer();
            customer5.setFirstName("Barry");
            customer5.setLastName("Allen");
            customer5.setAddress("9382 Star Labs BLVD");
            customer5.setPostal_code("92344");
            customer5.setPhone("5554445544");
            customer5.setDivision(division3);
            customerRepository.save(customer5);

            System.out.println("Sample customers loaded");
        } else {
            System.out.println("Customer already exists");
        }
    }
}
