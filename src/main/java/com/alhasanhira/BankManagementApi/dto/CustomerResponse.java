package com.alhasanhira.BankManagementApi.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.alhasanhira.BankManagementApi.model.Customer;

@JsonPropertyOrder({"id", "name", "email", "phone", "address"})
public class CustomerResponse {
    private final String id;
    private final String name;
    private final String email;
    private final String phone;
    private final String address;

    public CustomerResponse(String id, String name, String email, String phone, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAddress()
        );
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
}