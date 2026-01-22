package com.raiyan.LeatherBackend.Repository;

import com.raiyan.LeatherBackend.Entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Products, Long> {
}
