package com.wellsfargo.counselor.controllers;

import com.wellsfargo.counselor.entity.FinancialAdvisor;
import com.wellsfargo.counselor.repositories.FinancialAdvisorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/advisors")
public class FinancialAdvisorController {

    private final FinancialAdvisorRepository repository;

    public FinancialAdvisorController(FinancialAdvisorRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<FinancialAdvisor> getAllAdvisors() {
        return repository.findAll();
    }

    @PostMapping
    public FinancialAdvisor createAdvisor(@RequestBody FinancialAdvisor advisor) {
        return repository.save(advisor);
    }
}