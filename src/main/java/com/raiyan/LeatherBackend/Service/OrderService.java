package com.raiyan.LeatherBackend.Service;

import com.raiyan.LeatherBackend.Entity.*;
import com.raiyan.LeatherBackend.Repository.CartItemRepo;
import com.raiyan.LeatherBackend.Repository.CartRepo;
import com.raiyan.LeatherBackend.Repository.OrderRepo;
import com.raiyan.LeatherBackend.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private CartItemRepo cartItemRepo;

    @Autowired
    private UserRepo userRepo;

    public void confirmThePayment(String name, String phone, String address, String city){
        Cart cart = cartRepo.getTheLatestCart().orElse(new Cart());
        User user = new User(name, phone, address, city);

        userRepo.save(user);
        Order order = new Order();
        order.setOrderItems(new ArrayList<>());
        List<OrderItem> orderItems = new ArrayList<>();

        List<CartItem> specificCartItems = cart.getCartItems();

        for(CartItem c : specificCartItems){
            OrderItem o = new OrderItem();
            o.setQuantity(c.getQuantity());
            o.setProduct(c.getProduct());
            o.setOrder(order);
            orderItems.add(o);
        }
        order.setOrderItems(orderItems);
        order.setUser(user);
        orderRepo.save(order);

        cartItemRepo.deleteAll();
        cartRepo.deleteAll();
    }
}
