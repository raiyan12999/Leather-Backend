package com.raiyan.LeatherBackend.Repository;

import com.raiyan.LeatherBackend.Entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepo extends JpaRepository<CartItem, Long> {
}
