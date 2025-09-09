package com.example.demo.mapper;

import com.example.demo.DTO.EmployeeRequest;
import com.example.demo.DTO.EmployeeResponse;
import com.example.demo.entity.Employee;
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
