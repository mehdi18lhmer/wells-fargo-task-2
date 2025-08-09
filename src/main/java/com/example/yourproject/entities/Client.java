package com.example.yourproject.entities; // Make sure this package name matches your project

import javax.persistence.*;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int client_id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(unique = true)
    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    // Many clients can belong to one Advisor.
    // This is the "owning" side of the relationship.
    @ManyToOne
    @JoinColumn(name = "advisor_id", referencedColumnName = "advisor_id")
    private Advisor financialAdvisor;

    // A Client has one Portfolio.
    @OneToOne(mappedBy = "client")
    private Portfolio portfolio;

    public Client() {}

    public Client(String firstName, String lastName, String email, String phoneNumber, Advisor financialAdvisor, Portfolio portfolio) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.financialAdvisor = financialAdvisor;
        this.portfolio = portfolio;
    }

    // Getters and Setters
    public int getClient_id() { return client_id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public Advisor getFinancialAdvisor() { return financialAdvisor; }
    public void setFinancialAdvisor(Advisor financialAdvisor) { this.financialAdvisor = financialAdvisor; }
    public Portfolio getPortfolio() { return portfolio; }
    public void setPortfolio(Portfolio portfolio) { this.portfolio = portfolio; }
}