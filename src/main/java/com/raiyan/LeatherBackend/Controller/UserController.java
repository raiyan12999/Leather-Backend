package com.raiyan.LeatherBackend.Controller;

import com.raiyan.LeatherBackend.Entity.User;
import com.raiyan.LeatherBackend.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getUsers();
    }

    @PostMapping("/add")
    public String addUser(@RequestBody User user){

        userService.addAUser(user);
        return "User added successfully!";
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id){
        return userService.getAUser(id);
    }

    @DeleteMapping("/delete")
    public String deleteUser(@RequestParam Long id){

        userService.deleteAUser(id);
        return "User deleted successfully!";
    }
}
