package com.example.Lab2_Buoi11_BackendJava.service;

import com.example.Lab2_Buoi11_BackendJava.dto.CustomerRequest;
import com.example.Lab2_Buoi11_BackendJava.dto.CustomerResponse;
import com.example.Lab2_Buoi11_BackendJava.entity.Customer;
import com.example.Lab2_Buoi11_BackendJava.exception.NotFoundException;
import com.example.Lab2_Buoi11_BackendJava.mapper.CustomerMapper;
import com.example.Lab2_Buoi11_BackendJava.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll().stream().map(CustomerMapper::toDTO).collect(Collectors.toList());
    }

    public CustomerResponse getCustomerById(int id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new NotFoundException(id));

        return CustomerMapper.toDTO(customer);
    }

    public CustomerResponse createCustomer(CustomerRequest customerRequest) {
        Customer customer = CustomerMapper.toEntity(customerRequest);

        Customer createdCustomer = customerRepository.save(customer);

        return CustomerMapper.toDTO(createdCustomer);
    }

    public CustomerResponse updateCustomerById(int id, CustomerRequest customerRequest) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new NotFoundException(id));

        customer.setCustomerName(customerRequest.getCustomerName());
        customer.setCity(customerRequest.getCity());
        customer.setCountry(customerRequest.getCountry());
        customer.setPostalCode(customerRequest.getPostalCode());
        customer.setContactName(customerRequest.getContactName());
        customer.setAddress(customerRequest.getAddress());

        Customer updatedCustomer = customerRepository.save(customer);

        return CustomerMapper.toDTO(updatedCustomer);
    }

    public void deleteCustomerById(int id) {
        if(!customerRepository.existsById(id)) {
            throw new NotFoundException(id);
        }

        customerRepository.deleteById(id);
    }
}
