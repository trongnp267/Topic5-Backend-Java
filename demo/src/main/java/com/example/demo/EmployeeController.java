package com.example.demo;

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
    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping
    public ResponseEntity<?> getAllEmployees() {
        return new ResponseEntity<>(employeeRepository.findAll(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        return new ResponseEntity<>(employeeRepository.save(employee), HttpStatus.CREATED);
    }

    @PutMapping(value="/{employee_id}")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable Integer employee_id, @RequestBody Employee employeeUpdate) {
        Optional<Employee> employee = employeeRepository.findById(employee_id);

        employee.get().setLastName(employeeUpdate.getLastName());
        employee.get().setFirstName(employeeUpdate.getFirstName());
        employee.get().setBirthDate(employeeUpdate.getBirthDate());
        employee.get().setSupervisorId(employeeUpdate.getSupervisorId());

        return new ResponseEntity<>(employeeRepository.save(employee.get()), HttpStatus.OK);
    }

    @DeleteMapping(value="/{employee_id}")
    public ResponseEntity<Map<String, Object>> deleteEmployee(@PathVariable Integer employee_id) {
        return employeeRepository.findById(employee_id)
                .map(employee -> {
                    employeeRepository.delete(employee);

                    Map<String, Object> response = new HashMap<>();
                    response.put("deleted", true);

                    return new ResponseEntity<>(response, HttpStatus.OK);
                })
                .orElseGet(() -> {
                    Map<String, Object> response = new HashMap<>();
                    response.put("deleted", false);

                    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
                });
    }

    @GetMapping(value="/{employee_id}")
    public ResponseEntity<Optional<Employee>> getEmployeeById(@PathVariable Integer employee_id) {
        return new ResponseEntity<>(employeeRepository.findById(employee_id), HttpStatus.OK);
    }
}
