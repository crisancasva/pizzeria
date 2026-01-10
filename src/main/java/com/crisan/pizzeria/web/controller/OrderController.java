package com.crisan.pizzeria.web.controller;


import com.crisan.pizzeria.persistence.entity.OrderEntity;
import com.crisan.pizzeria.persistence.projection.OrderSummary;
import com.crisan.pizzeria.service.OrderService;
import com.crisan.pizzeria.service.dto.RandomOrderDto;
import org.springframework.beans.factory.annotation.Autowired;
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
    public ResponseEntity<List<OrderEntity>> getAll(){
        return ResponseEntity.ok(this.orderService.getAll());
    }

    @GetMapping("/today")
    public ResponseEntity<List<OrderEntity>> getTodayOrders(){
        return ResponseEntity.ok(orderService.getTodayOrder());
    }

    @GetMapping("/outside")
    public ResponseEntity<List<OrderEntity>> getOutSideOrders(){
        return ResponseEntity.ok(this.orderService.getOutOrders());
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<List<OrderEntity>> getOutSideOrders(@PathVariable String id){
        return ResponseEntity.ok(this.orderService.getCustomerOrder(id));
    }

    @GetMapping("/summary/{id}")
    public ResponseEntity<OrderSummary> getSummary(@PathVariable int id){
        return ResponseEntity.ok(this.orderService.getSummary(id));
    }

    @PostMapping("/random")
    public ResponseEntity<Boolean> randomOrder(@RequestBody RandomOrderDto dto){
        return ResponseEntity.ok(this.orderService.saveRandomOrder(dto));

    }

}
