package com.example.Lab1_Buoi12_BackendJava.mapper;

import com.example.Lab1_Buoi12_BackendJava.dto.EmployeeRequest;
import com.example.Lab1_Buoi12_BackendJava.dto.EmployeeResponse;
import com.example.Lab1_Buoi12_BackendJava.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    public static EmployeeResponse toResponse(Employee employee) {
        EmployeeResponse dto = new EmployeeResponse(employee.getId(), employee.getFirstName(), employee.getLastName(), employee.getBirthDate(), employee.getSupervisorId());

        return dto;
    }

    public static Employee toEntity(EmployeeRequest dto) {
        Employee entity = new Employee();

        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setBirthDate(dto.getBirthDate());
        entity.setSupervisorId(dto.getSupervisorId());

        return entity;
    }
}
