package com.raiyan.LeatherBackend.Service;

import com.raiyan.LeatherBackend.Entity.Cart;
import com.raiyan.LeatherBackend.Repository.CartRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepo cartRepo;
    public List<Cart> getCart(){
        return cartRepo.findAll();
    }
}
