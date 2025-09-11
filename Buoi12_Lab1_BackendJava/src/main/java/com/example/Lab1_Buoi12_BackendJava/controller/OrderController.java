package com.example.Lab1_Buoi12_BackendJava.controller;

import com.example.Lab1_Buoi12_BackendJava.dto.OrderRequest;
import com.example.Lab1_Buoi12_BackendJava.dto.OrderResponse;
import com.example.Lab1_Buoi12_BackendJava.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        List<OrderResponse> list = orderService.getAllOrders();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping(value = "/employee/{employeeId}")
    public ResponseEntity<List<OrderResponse>> getAllOrdersByEmployee(@PathVariable int employeeId) {
        List<OrderResponse> list = orderService.getOrdersByEmployeeId(employeeId);

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping(value = "{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable int id) {
        OrderResponse order = orderService.getOrderById(id);

        return new ResponseEntity<>(order, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse order = orderService.createOrder(orderRequest);

        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }

    @PutMapping(value = "{id}")
    public ResponseEntity<OrderResponse> updateOrderById(@PathVariable int id, @RequestBody OrderRequest orderRequest) {
        OrderResponse order = orderService.updateOrderById(id, orderRequest);

        return new ResponseEntity<>(order, HttpStatus.OK);
    }

    @DeleteMapping(value = "{id}")
    public ResponseEntity<OrderResponse> deleteOrderById(@PathVariable int id) {
        orderService.deleteOrderById(id);

        return ResponseEntity.noContent().build();
    }
}
