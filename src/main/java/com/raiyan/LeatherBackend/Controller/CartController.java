package com.raiyan.LeatherBackend.Controller;

import com.raiyan.LeatherBackend.Entity.Cart;
import com.raiyan.LeatherBackend.Entity.Products;
import com.raiyan.LeatherBackend.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/add")
    public Cart addToCart(@RequestParam Long prodId,
                            @RequestParam int quantity){
        Cart cart = cartService.addOrCreateNewCart(prodId, quantity);
        return cart;

    }

    @DeleteMapping("/delete/{id}")
    public String DeleteCart(@PathVariable Long id){
        cartService.deleteTheCart(id);
        return "Cart Deleted successfully";
    }

}
