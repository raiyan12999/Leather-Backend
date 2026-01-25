package com.raiyan.LeatherBackend.Controller;

import com.raiyan.LeatherBackend.Entity.Cart;
import com.raiyan.LeatherBackend.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public List<Cart> getAllCarts(){
        return cartService.getCart();
    }

//    @PostMapping("/add")

}
