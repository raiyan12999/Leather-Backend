package com.raiyan.LeatherBackend.Repository;

import com.raiyan.LeatherBackend.Entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepo extends JpaRepository<CartItem, Long> {

    @Query("select ci from CartItem ci where ci.product.name = :prodName limit 1")
    public Optional<CartItem> filterCartItemByName(String prodName);
}
