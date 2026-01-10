package com.crisan.pizzeria.service;

import com.crisan.pizzeria.persistence.entity.OrderEntity;
import com.crisan.pizzeria.persistence.projection.OrderSummary;
import com.crisan.pizzeria.persistence.repository.OrderRepository;
import com.crisan.pizzeria.service.dto.RandomOrderDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class OrderService {
    private static final String DELIVERY ="D";
    private static final String CARRYOUT ="C";
    private static final String ON_SITE ="S";

    private final OrderRepository orderRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderEntity> getAll(){

        List<OrderEntity> orders =this.orderRepository.findAll();
        orders.forEach(orderEntity -> System.out.println(orderEntity.getCustomer().getName()));
        return orders;
    }

    public List<OrderEntity> getTodayOrder(){
        LocalDateTime today = LocalDate.now().atTime(0,0);
        return this.orderRepository.findAllByDateAfter(today);
    }

    public List<OrderEntity> getOutOrders(){
        List<String> methods = Arrays.asList(DELIVERY,CARRYOUT);
        return this.orderRepository.findAllByMethodIn(methods);
    }

    public List<OrderEntity> getCustomerOrder(String idCostumer){
        return this.orderRepository.findCustomerOrders(idCostumer);
    }

    public OrderSummary getSummary(int orderId){
        return this.orderRepository.findSummary(orderId);
    }

    @Transactional
    public boolean saveRandomOrder(RandomOrderDto dto){
        return this.orderRepository.saveRandomOrder(dto.getIdCostumer(), dto.getMethod());
    }

}
