package com.raiyan.LeatherBackend.Repository;

import com.raiyan.LeatherBackend.Entity.Categories;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Categories, Long> {
}
