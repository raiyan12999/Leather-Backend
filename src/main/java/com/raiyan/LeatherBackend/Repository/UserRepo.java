package com.raiyan.LeatherBackend.Repository;

import com.raiyan.LeatherBackend.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
}
