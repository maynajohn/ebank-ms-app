package me.enset.ebankmsapp.service;

import me.enset.ebankmsapp.repository.CustumerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private CustumerRepository custumerRepository;


    public CustomerService(CustumerRepository costumerRepository) {
        this.custumerRepository = costumerRepository;
    }

    public List<Costumer> getAllCostumers(){
        return custumerRepository.findAll();
    }
}