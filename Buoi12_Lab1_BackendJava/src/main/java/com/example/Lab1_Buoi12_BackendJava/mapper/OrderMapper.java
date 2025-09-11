package com.example.Lab1_Buoi12_BackendJava.mapper;

import com.example.Lab1_Buoi12_BackendJava.dto.OrderRequest;
import com.example.Lab1_Buoi12_BackendJava.dto.OrderResponse;
import com.example.Lab1_Buoi12_BackendJava.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
@Component
public interface OrderMapper {

    @Mapping(target = "employeeId", source = "employee.id")
    OrderResponse toDTO(Order order);

    @Mapping(target = "employee.id", source = "employeeId")
    Order toEntity(OrderRequest orderDTO);
}
