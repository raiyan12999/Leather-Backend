package com.raiyan.LeatherBackend.Controller;

import com.raiyan.LeatherBackend.Entity.CartItem;
import com.raiyan.LeatherBackend.Service.CartItemService;
import com.raiyan.LeatherBackend.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/CartItem")
public class CartItemController {

    @Autowired
    private CartItemService cartItemService;

    @GetMapping
    public List<CartItem> getAllCartItems(){
        return cartItemService.getCartItems();
    }
}
