package com.wellsfargo.counselor.controllers;

import com.wellsfargo.counselor.entity.Portfolio;
import com.wellsfargo.counselor.repositories.PortfolioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/portfolios")
public class PortfolioController {

    private final PortfolioRepository repository;

    public PortfolioController(PortfolioRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Portfolio> getAllPortfolios() {
        return repository.findAll();
    }

    @PostMapping
    public Portfolio createPortfolio(@RequestBody Portfolio portfolio) {
        return repository.save(portfolio);
    }
}