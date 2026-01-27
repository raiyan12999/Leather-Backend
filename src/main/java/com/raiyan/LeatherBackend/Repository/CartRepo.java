package com.raiyan.LeatherBackend.Repository;

import com.raiyan.LeatherBackend.Entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepo extends JpaRepository<Cart, Long> {

    @Query("select c from Cart c order by c.createdAt desc limit 1")
    public Optional<Cart> getTheLatestCart();
}
