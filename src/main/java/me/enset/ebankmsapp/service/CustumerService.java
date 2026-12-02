package me.enset.ebankmsapp.service;

import me.enset.ebankmsapp.entities.Custumer;
import me.enset.ebankmsapp.repository.CustumerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CostumerService {
    private CustumerRepository costumerRepository;


    public CostumerService(CustumerRepository costumerRepository) {
        this.costumerRepository = costumerRepository;
    }

    public List<Custumer> getAllCostumers(){
        return costumerRepository.findAll();
    }
}
