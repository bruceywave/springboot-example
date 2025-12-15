package com.example.virtualthreads.controller;

import com.example.virtualthreads.entity.User;
import com.example.virtualthreads.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 创建用户
     */
    @PostMapping
    public CompletableFuture<ResponseEntity<User>> createUser(@RequestBody User user) {
        return userService.createUser(user)
                .thenApply(savedUser -> new ResponseEntity<>(savedUser, HttpStatus.CREATED));
    }

    /**
     * 获取所有用户
     */
    @GetMapping
    public CompletableFuture<ResponseEntity<List<User>>> getAllUsers() {
        return userService.getAllUsers()
                .thenApply(users -> new ResponseEntity<>(users, HttpStatus.OK));
    }

    /**
     * 根据ID获取用户
     */
    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<User>> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .thenApply(user -> {
                    if (user != null) {
                        return new ResponseEntity<>(user, HttpStatus.OK);
                    } else {
                        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                    }
                });
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<Void>> deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id)
                .thenApply(v -> new ResponseEntity<>(HttpStatus.NO_CONTENT));
    }
}
