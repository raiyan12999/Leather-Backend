package com.raiyan.LeatherBackend.Service;

import com.raiyan.LeatherBackend.Entity.CartItem;
import com.raiyan.LeatherBackend.Repository.CartItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartItemService {

    @Autowired
    private CartItemRepo cartItemRepo;

    public List<CartItem> getCartItems(){
        return cartItemRepo.findAll();
    }

    public void deleteTheCart(Long id){
        cartItemRepo.deleteById(id);
    }




}
