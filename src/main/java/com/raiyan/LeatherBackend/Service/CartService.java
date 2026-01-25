package com.raiyan.LeatherBackend.Service;

import com.raiyan.LeatherBackend.Entity.Cart;
import com.raiyan.LeatherBackend.Entity.CartItem;
import com.raiyan.LeatherBackend.Entity.Products;
import com.raiyan.LeatherBackend.Repository.CartItemRepo;
import com.raiyan.LeatherBackend.Repository.CartRepo;
import com.raiyan.LeatherBackend.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private CartItemRepo cartItemRepo;

    @Autowired
    private ProductRepo productRepo;
    public List<Cart> getCart(){
        return cartRepo.findAll();
    }

    public Cart addOrCreateNewCart(long prodId, int quantity){
        Products product = productRepo.findById(prodId).orElse(new Products());
        System.out.println(product.getName());

        // Before making a carItem, you have to check whether
        // there is already a cartItem with the same product. The following method
        // finds the specific cartItem based on products name
        CartItem cartItem = cartItemRepo.filterCartItemByName(product.getName()).orElse(new CartItem());
        // Because the above function returns optional type

        if(cartItem.getId() != 0){
              cartItem.setQuantity(quantity);
              Cart cart = new Cart();
              List<CartItem> cartItems = new ArrayList<>(Arrays.asList(cartItem));
              cart.setCartItems(cartItems);
              cartItem.setCart(cart);
              System.out.println(cart.getCartItems());
              cartRepo.save(cart);
              return cart;
        } else {
            cartItem.setQuantity(quantity);
            cartItem.setProduct(product);
            Cart cart = new Cart();
            List<CartItem> cartItems = new ArrayList<>(Arrays.asList(cartItem));
            cart.setCartItems(cartItems);
            cartItem.setCart(cart);
            System.out.println(cart.getCartItems());
            cartRepo.save(cart);
            return cart;

        }



    }
}
