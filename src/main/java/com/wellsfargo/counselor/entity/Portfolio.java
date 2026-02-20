package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long portfolioId;

    private LocalDate creationDate;

    @OneToOne
    @JoinColumn(name = "client_id")
    @JsonBackReference
    private Client client;

    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Security> securities;

    public Portfolio() {}

    public Portfolio(LocalDate creationDate, Client client, List<Security> securities) {
        this.creationDate = creationDate;
        this.client = client;
        this.securities = securities;
    }

    public Long getPortfolioId() { return portfolioId; }
    public LocalDate getCreationDate() { return creationDate; }
    public Client getClient() { return client; }
    public List<Security> getSecurities() { return securities; }

    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }
    public void setClient(Client client) { this.client = client; }
    public void setSecurities(List<Security> securities) { this.securities = securities; }
}