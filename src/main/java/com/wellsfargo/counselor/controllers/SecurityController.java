package com.wellsfargo.counselor.controllers;

import com.wellsfargo.counselor.entity.Security;
import com.wellsfargo.counselor.repositories.SecurityRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/securities")
public class SecurityController {

    private final SecurityRepository repository;

    public SecurityController(SecurityRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Security> getAllSecurities() {
        return repository.findAll();
    }

    @PostMapping
    public Security createSecurity(@RequestBody Security security) {
        return repository.save(security);
    }
}