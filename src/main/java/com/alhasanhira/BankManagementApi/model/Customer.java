package com.alhasanhira.BankManagementApi.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    private String phone;
    private String address;

    @OneToMany(mappedBy = "owner")
    private List<BankAccount> accounts = new ArrayList<>();

    protected Customer() { }   // JPA needs a no-argument constructor

    public Customer(String name, String email, String phone, String address) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public List<BankAccount> getAccounts() { return accounts; }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }

    @Override
    public String toString() {
        return """
        Customer ID: %s
        Name: %s
        Email: %s
        Phone: %s
        Address: %s
        """.formatted(id, name, email, phone, address);
    }
}