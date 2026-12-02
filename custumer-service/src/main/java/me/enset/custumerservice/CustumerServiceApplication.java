package me.enset.custumerservice;

import me.enset.custumerservice.entities.Customer;
import me.enset.custumerservice.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class CustumerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustumerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerService customerService) {
        return args -> {
            List<String> names = List.of("Mohamed", "Imane", "Yassine");
            names.forEach(name -> customerService.saveCustomer(Customer.builder()
                    .name(name)
                    .email(name + "@gmail.com")
                    .build()));
        };
    }
}