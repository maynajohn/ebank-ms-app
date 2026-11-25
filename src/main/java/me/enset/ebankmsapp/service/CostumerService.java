package me.enset.ebankmsapp.service;

import me.enset.ebankmsapp.repository.CustumerRepository;
import org.springframework.stereotype.Service;

@Service
public class CostumerService {
    private CustumerRepository costumerRepository;


    public CostumerService(CustumerRepository costumerRepository) {
        this.costumerRepository = costumerRepository;
    }
}
