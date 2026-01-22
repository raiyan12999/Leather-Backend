package com.raiyan.LeatherBackend.Repository;

import com.raiyan.LeatherBackend.Entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepo extends JpaRepository<Cart, Long> {
}
