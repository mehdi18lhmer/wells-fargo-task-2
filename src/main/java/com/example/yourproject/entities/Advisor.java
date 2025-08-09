package com.example.yourproject.entities; // Make sure this package name matches your project

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Set;

@Entity
@Table(name = "financial_advisors")
public class Advisor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int advisor_id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(unique = true) // Matches the unique index from your DBML
    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    // A Advisor can have many clients.
    // "mappedBy" points to the 'financialAdvisor' field in the Client class.
    // This side is NOT the owner of the relationship.
    @OneToMany(mappedBy = "financialAdvisor")
    private Set<Client> clients;

    // JPA requires a no-argument constructor
    public Advisor() {}

    // Constructor to initialize all instance variables
    public Advisor(String firstName, String lastName, String email, String phoneNumber, Set<Client> clients) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.clients = clients;
    }

    // Getters
    public int getAdvisor_id() { return advisor_id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public Set<Client> getClients() { return clients; }

    // Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setClients(Set<Client> clients) { this.clients = clients; }
}