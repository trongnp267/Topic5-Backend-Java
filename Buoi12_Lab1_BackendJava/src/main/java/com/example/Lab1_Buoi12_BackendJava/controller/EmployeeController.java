package com.example.Lab1_Buoi12_BackendJava.controller;

import com.example.Lab1_Buoi12_BackendJava.dto.EmployeeRequest;
import com.example.Lab1_Buoi12_BackendJava.dto.EmployeeResponse;
import com.example.Lab1_Buoi12_BackendJava.repository.EmployeeRepository;
import com.example.Lab1_Buoi12_BackendJava.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees(){
        List<EmployeeResponse> employeeResponseList = employeeService.getAllEmployees();

        return new ResponseEntity<>(employeeResponseList, HttpStatus.OK);
    }

    @GetMapping(value="/{employee_id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable int employee_id){
        EmployeeResponse employeeResponse = employeeService.getEmployeeById(employee_id);

        return new ResponseEntity<>(employeeResponse, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest employeeRequest){
        EmployeeResponse employeeCreated = employeeService.createEmployee(employeeRequest);

        return new ResponseEntity<>(employeeCreated, HttpStatus.CREATED);
    }

    @PutMapping(value="/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable int id, @Valid @RequestBody EmployeeRequest employeeRequest){
        EmployeeResponse employeeUpdated = employeeService.updateEmployee(id, employeeRequest);

        return new ResponseEntity<>(employeeUpdated, HttpStatus.OK);
    }

    @DeleteMapping(value="/{id}")
    public ResponseEntity<EmployeeResponse> deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }
}
