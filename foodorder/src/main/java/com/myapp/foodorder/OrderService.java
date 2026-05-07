package com.myapp.foodorder;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class OrderService {
    private OrderRepository orderRepository;
    private UserRepository userRepository;
    private RestaurantRepository restaurantRepository;

    public OrderService(OrderRepository orderRepository, RestaurantRepository restaurantRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.restaurantRepository = restaurantRepository;
        this.userRepository = userRepository;
    }

    public Order placeOrder(Long userId, Long restaurantId, Order order) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Restaurant restaurant = restaurantRepository.findById(restaurantId).orElseThrow(() -> new RuntimeException("Restaurent not found"));
        order.setUser(user);
        order.setRestaurant(restaurant);
        order.setStatus("PLACED");
        return orderRepository.save(order);
    }
    public List<Order>getMyOrder(Long userId){
        return orderRepository.findByUserId(userId);
    }
    public String cancelOrder(Long orderId){
        Order order=orderRepository.findById(orderId).orElseThrow(() ->new RuntimeException("Order not found"));
        order.setStatus("CANCEL");
        orderRepository.save(order);
        return "Order Cancelled";
    }

}