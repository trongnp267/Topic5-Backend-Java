package com.example.demo.service;

import com.example.demo.DTO.EmployeeRequest;
import com.example.demo.DTO.EmployeeResponse;
import com.example.demo.entity.Employee;
import com.example.demo.exception.NotFoundException;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(EmployeeMapper::toResponse)
                .collect(Collectors.toList());
    }

    public EmployeeResponse getEmployeeById(int employee_id) {
        Employee employee = employeeRepository.findById(employee_id).orElseThrow(() -> new NotFoundException(employee_id));

        return EmployeeMapper.toResponse(employee);
    }

    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {
        Employee employee = EmployeeMapper.toEntity(employeeRequest);

        Employee createdEmployee = employeeRepository.save(employee);

        return  EmployeeMapper.toResponse(createdEmployee);
    }

    public EmployeeResponse updateEmployee(int id, EmployeeRequest employeeRequest) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new NotFoundException(id));

        employee.setFirstName(employeeRequest.getFirstName());
        employee.setLastName(employeeRequest.getLastName());
        employee.setBirthDate(employeeRequest.getBirthDate());
        employee.setSupervisorId(employeeRequest.getSupervisorId());

        Employee updatedEmployee = employeeRepository.save(employee);

        return EmployeeMapper.toResponse(updatedEmployee);
    }

    public void deleteEmployee(int id) {
        if(!employeeRepository.existsById(id)) {
            throw new NotFoundException(id);
        }

        employeeRepository.deleteById(id);
    }
}
