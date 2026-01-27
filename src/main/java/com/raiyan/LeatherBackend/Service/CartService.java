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

    public Cart addOrCreateNewCart(Long prodId, int quantity){
        Products product = productRepo.findById(prodId).orElse(new Products());
        System.out.println(product.getName());

        // Before making a carItem, you have to check whether
        // there is already a cartItem with the same product. The following method
        // finds the specific cartItem based on products name
        CartItem cartItem = cartItemRepo.filterCartItemByName(product.getName()).orElse(new CartItem());
        // Because the above function returns optional type

        // Now to find whether the latest cart exists
        // Or not (if the cart table is empty)

        Cart cart = cartRepo.getTheLatestCart().orElse(new Cart());

        // The below is considering there is latest cart
        if(cartItem.getId() != null){
            // Meaning: If you found a cartItem with a same product name
            cartItem.setQuantity(quantity);
            List<CartItem> specificCartItems = cart.getCartItems();

            for(CartItem c : specificCartItems){
                if(c.getProduct().getName().equalsIgnoreCase(product.getName())){
                    c = cartItem;
                    c.setCart(cart);
                    cartRepo.save(cart);
                    return cart;
                }
                cart.getCartItems().add(cartItem);
                cartItem.setCart(cart);
                cartRepo.save(cart);
                return cart;
            }
//            System.out.println(cart.getId());
//            cartItem.setQuantity(quantity);
//            List<CartItem> cartItems = new ArrayList<>(Arrays.asList(cartItem));
//            cart.setCartItems(cartItems);
//            cartItem.setCart(cart);
//            System.out.println(cart.getCartItems());
//            cartRepo.save(cart);
//            return cart;
        } else {
            // If you didn't find the cartItem with the same product name
            System.out.println(cart.getId());
            cartItem.setQuantity(quantity);
            cartItem.setProduct(product);
//            List<CartItem> cartItems = new ArrayList<>(Arrays.asList(cartItem));
//            cart.setCartItems(cartItems);
            cart.getCartItems().add(cartItem);
            cartItem.setCart(cart);
            System.out.println(cart.getCartItems());
            cartRepo.save(cart);


        }

        return cart;

    }

    public void deleteTheCart(Long id){
        cartRepo.deleteById(id);
    }
}
