package com.myapp.foodorder;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @PostMapping("/place/{userId}/{restaurantId}")
    public Order placeOrder(@PathVariable Long userId, @PathVariable Long restaurantId, @RequestBody Order order){
        return orderService.placeOrder(userId,restaurantId,order);
    }
    @GetMapping("/my/{userId}")
    public List<Order>getMyOrder(@PathVariable Long userId){
        return orderService.getMyOrder(userId);
    }
    @DeleteMapping("/cancel/orderId")
    public String cancelOrder(@PathVariable Long orderId){
        return orderService.cancelOrder(orderId);
    }

}
