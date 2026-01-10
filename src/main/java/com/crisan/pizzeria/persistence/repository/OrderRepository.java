package com.crisan.pizzeria.persistence.repository;

import com.crisan.pizzeria.persistence.entity.OrderEntity;
import com.crisan.pizzeria.persistence.projection.OrderSummary;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends ListCrudRepository<OrderEntity, Integer> {
    List<OrderEntity> findAllByDateAfter(LocalDateTime date);

    List<OrderEntity> findAllByMethodIn(List<String> methods);

    @Query(value = "Select * FROM pizza_order Where id_costumer", nativeQuery = true)
    List<OrderEntity> findCustomerOrders(@Param("id") String idCostumer);

    @Query(
            value = """
                    SELECT 
                        po.id_order AS idOrder,
                        cu.name AS customerName,
                        po.date AS orderDate,
                        po.total AS orderTotal,
                        GROUP_CONCAT(pi.name) AS pizzaNames
                    FROM pizza_order po
                    INNER JOIN costumer cu ON po.id_costumer = cu.id_costumer
                    INNER JOIN order_item oi ON po.id_order = oi.id_order
                    INNER JOIN pizza pi ON oi.id_pizza = pi.id_pizza
                    WHERE po.id_order = :orderId
                    GROUP BY po.id_order, cu.name, po.date, po.total
                    """,
            nativeQuery = true
    )
    OrderSummary findSummary(@Param("orderId") Integer orderId);

    @Procedure(value = "take_random_pizza_order", outputParameterName = "order_taken")
    boolean saveRandomOrder(@Param("id_costumer") String idCostumer,
                            @Param("method") String method);
}
