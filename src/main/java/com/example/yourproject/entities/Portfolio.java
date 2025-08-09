/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.yourproject.entities;

import javax.persistence.*;
import java.util.Date;
import java.util.Set;

/**
 *
 * @author mehdi
 */

@Entity
@Table(name = "portfolios")
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int portfolio_id;

    @Column(name = "creation_date")
    private Date creationDate;

    // This is the owning side of the one-to-one relationship with Client.
    @OneToOne
    @JoinColumn(name = "client_id", referencedColumnName = "client_id", unique = true)
    private Client client;
    
    // A Portfolio can have many securities.
    @OneToMany(mappedBy = "portfolio")
    private Set<Security> securities;

    public Portfolio() {}

    public Portfolio(Date creationDate, Client client, Set<Security> securities) {
        this.creationDate = creationDate;
        this.client = client;
        this.securities = securities;
    }

    // Getters and Setters
    public int getPortfolio_id() { return portfolio_id; }
    public Date getCreationDate() { return creationDate; }
    public void setCreationDate(Date creationDate) { this.creationDate = creationDate; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Set<Security> getSecurities() { return securities; }
    public void setSecurities(Set<Security> securities) { this.securities = securities; }
}
