package com.raiyan.LeatherBackend.Service;

import com.raiyan.LeatherBackend.Entity.User;
import com.raiyan.LeatherBackend.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.file.attribute.UserDefinedFileAttributeView;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public List<User> getUsers(){
        return userRepo.findAll();
    }

    public void addAUser(User user){
        userRepo.save(user);
    }

    public User getAUser(Long id){
        return userRepo.findById(id).orElse(new User());
    }

    public void deleteAUser(Long id){
        userRepo.deleteById(id);
    }
}
