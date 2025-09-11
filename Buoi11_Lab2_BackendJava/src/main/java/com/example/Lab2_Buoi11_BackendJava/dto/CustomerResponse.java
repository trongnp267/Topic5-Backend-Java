package com.example.Lab2_Buoi11_BackendJava.dto;

public class CustomerResponse {
    private int id;
    private String address;
    private String city;
    private String contactName;
    private String country;
    private String customerName;
    private String postalCode;

    public CustomerResponse(int id, String address, String city, String contactName, String country, String customerName, String postalCode) {
        this.id = id;
        this.address = address;
        this.city = city;
        this.contactName = contactName;
        this.country = country;
        this.customerName = customerName;
        this.postalCode = postalCode;
    }

    public int getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public String getCity() {
        return city;
    }

    public String getContactName() {
        return contactName;
    }

    public String getCountry() {
        return country;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPostalCode() {
        return postalCode;
    }
}
