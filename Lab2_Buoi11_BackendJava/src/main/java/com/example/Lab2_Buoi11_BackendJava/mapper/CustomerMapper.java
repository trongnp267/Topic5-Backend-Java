package com.example.Lab2_Buoi11_BackendJava.mapper;

import com.example.Lab2_Buoi11_BackendJava.dto.CustomerRequest;
import com.example.Lab2_Buoi11_BackendJava.dto.CustomerResponse;
import com.example.Lab2_Buoi11_BackendJava.entity.Customer;

public class CustomerMapper {
    public static Customer toEntity(CustomerRequest customerRequest) {
        Customer customer = new Customer();

        customer.setCustomerName(customerRequest.getCustomerName());
        customer.setAddress(customerRequest.getAddress());
        customer.setCity(customerRequest.getCity());
        customer.setCountry(customerRequest.getCountry());
        customer.setContactName(customerRequest.getContactName());
        customer.setPostalCode(customerRequest.getPostalCode());

        return  customer;
    }

    public static CustomerResponse toDTO(Customer customer) {
        CustomerResponse dto = new CustomerResponse(customer.getId(), customer.getAddress(), customer.getCity(), customer.getContactName(), customer.getCountry(), customer.getCustomerName(), customer.getPostalCode());

        return dto;
    }
}
