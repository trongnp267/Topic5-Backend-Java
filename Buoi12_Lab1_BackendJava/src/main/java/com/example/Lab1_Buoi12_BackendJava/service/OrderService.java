package com.example.Lab1_Buoi12_BackendJava.service;

import com.example.Lab1_Buoi12_BackendJava.dto.OrderRequest;
import com.example.Lab1_Buoi12_BackendJava.dto.OrderResponse;
import com.example.Lab1_Buoi12_BackendJava.entity.Employee;
import com.example.Lab1_Buoi12_BackendJava.entity.Order;
import com.example.Lab1_Buoi12_BackendJava.exception.NotFoundException;
import com.example.Lab1_Buoi12_BackendJava.mapper.OrderMapper;
import com.example.Lab1_Buoi12_BackendJava.repository.EmployeeRepository;
import com.example.Lab1_Buoi12_BackendJava.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final EmployeeRepository employeeRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository, OrderMapper orderMapper, EmployeeRepository employeeRepository) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
        this.employeeRepository = employeeRepository;
    }

    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAll();

        return orders.stream().map(orderMapper::toDTO).collect(Collectors.toList());
    }

    public OrderResponse getOrderById(int id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new NotFoundException(id));

        return orderMapper.toDTO(order);
    }

    public OrderResponse createOrder(OrderRequest orderRequest) {
        Order order = orderMapper.toEntity(orderRequest);

        Employee employee = employeeRepository.findById(orderRequest.getEmployeeId()).orElseThrow(() -> new NotFoundException(orderRequest.getEmployeeId()));

        order.setEmployee(employee);

        orderRepository.save(order);

        return orderMapper.toDTO(order);
    }

    public OrderResponse updateOrderById(int id, OrderRequest orderRequest) {
        if(!orderRepository.existsById(id)) {
            throw new NotFoundException(id);
        }

        Order order = orderMapper.toEntity(orderRequest);
        order.setId(id);

        orderRepository.save(order);

        return orderMapper.toDTO(order);
    }

    public void deleteOrderById(int id) {
        if(!orderRepository.existsById(id)) {
            throw new NotFoundException(id);
        }

        orderRepository.deleteById(id);
    }

    public List<OrderResponse> getOrdersByEmployeeId(int id) {
        List<Order> orders = orderRepository.findByEmployee_Id(id);

        return orders.stream().map(orderMapper::toDTO).collect(Collectors.toList());
    }
}
