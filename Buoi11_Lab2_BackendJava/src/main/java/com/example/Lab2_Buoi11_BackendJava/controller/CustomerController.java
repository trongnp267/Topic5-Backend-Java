package com.example.Lab2_Buoi11_BackendJava.controller;

import com.example.Lab2_Buoi11_BackendJava.dto.CustomerRequest;
import com.example.Lab2_Buoi11_BackendJava.dto.CustomerResponse;
import com.example.Lab2_Buoi11_BackendJava.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value="/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAllCustomers(){
        List<CustomerResponse> customerResponseList = customerService.getAllCustomers();

        return new ResponseEntity<>(customerResponseList, HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable int id){
        CustomerResponse customerResponse = customerService.getCustomerById(id);

        return new ResponseEntity<>(customerResponse, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerRequest customerRequest){
        CustomerResponse customerCreated = customerService.createCustomer(customerRequest);

        return new ResponseEntity<>(customerCreated, HttpStatus.CREATED);
    }

    @PutMapping(value="/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable int id, @Valid @RequestBody CustomerRequest customerRequest){
        CustomerResponse customerUpdate =  customerService.updateCustomerById(id, customerRequest);

        return new ResponseEntity<>(customerUpdate, HttpStatus.OK);
    }

    @DeleteMapping(value="{id}")
    public ResponseEntity<CustomerResponse> deleteCustomer(@PathVariable int id){
        customerService.deleteCustomerById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
