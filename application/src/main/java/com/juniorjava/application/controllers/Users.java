package com.juniorjava.application.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.*;

import com.juniorjava.application.models.UsersModel;
import com.juniorjava.application.services.UserService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/users") 
public class Users {

    @Autowired
    private UserService userService;

    
    @GetMapping
    public ResponseEntity<List<UsersModel>> getUsers() {
        List<UsersModel> users = userService.getAllUsers();
        return ResponseEntity.ok(users); 
    }

    
    @GetMapping("/{nik}")
    public ResponseEntity<UsersModel> getUser(@PathVariable String nik) {
        return userService.getUserByNik(nik)
                .map(user -> ResponseEntity.ok(user)) 
                .orElse(ResponseEntity.notFound().build()); 
    }

    
    @PostMapping("/create")
    public ResponseEntity<UsersModel> AddUser(@RequestBody UsersModel newUser) {
        UsersModel savedUser = userService.createUser(newUser);
        
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    
    @PatchMapping("/update/{nik}")
    public ResponseEntity<UsersModel> getUpdateUser(@PathVariable String nik, @RequestBody UsersModel updatedUser) {
        try {
            UsersModel savedUser = userService.updateUser(nik, updatedUser);
            return ResponseEntity.ok(savedUser); 
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); 
        }
    }

    @DeleteMapping("/{nik}")
    public void deleteUser(@PathVariable String nik) {
         userService.deleteUserByNik(nik);
    }

    @GetMapping("/search")
public ResponseEntity<List<UsersModel>> searchingUsers(
    @RequestParam(required = false, defaultValue = "") String nik,
    @RequestParam(required = false, defaultValue = "") String fullName) {
    return ResponseEntity.ok(userService.searchUser(nik, fullName));
}
}

