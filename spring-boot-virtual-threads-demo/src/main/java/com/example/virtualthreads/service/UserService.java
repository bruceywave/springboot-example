package com.example.virtualthreads.service;

import com.example.virtualthreads.entity.User;
import com.example.virtualthreads.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /**
     * 创建用户（使用虚拟线程异步执行）
     */
    @Async
    public CompletableFuture<User> createUser(User user) {
        // 模拟耗时操作（如API调用、文件处理等）
        simulateLongRunningOperation(1000);
        
        User savedUser = userRepository.save(user);
        System.out.println("User created with ID: " + savedUser.getId() + ", Thread: " + Thread.currentThread().getName());
        
        return CompletableFuture.completedFuture(savedUser);
    }

    /**
     * 获取所有用户（使用虚拟线程异步执行）
     */
    @Async
    public CompletableFuture<List<User>> getAllUsers() {
        // 模拟耗时数据库查询
        simulateLongRunningOperation(500);
        
        List<User> users = userRepository.findAll();
        System.out.println("Fetched " + users.size() + " users, Thread: " + Thread.currentThread().getName());
        
        return CompletableFuture.completedFuture(users);
    }

    /**
     * 获取单个用户（使用虚拟线程异步执行）
     */
    @Async
    public CompletableFuture<User> getUserById(Long id) {
        // 模拟耗时数据库查询
        simulateLongRunningOperation(300);
        
        User user = userRepository.findById(id).orElse(null);
        System.out.println("Fetched user with ID: " + id + ", Thread: " + Thread.currentThread().getName());
        
        return CompletableFuture.completedFuture(user);
    }

    /**
     * 删除用户（使用虚拟线程异步执行）
     */
    @Async
    public CompletableFuture<Void> deleteUser(Long id) {
        // 模拟耗时操作
        simulateLongRunningOperation(800);
        
        userRepository.deleteById(id);
        System.out.println("Deleted user with ID: " + id + ", Thread: " + Thread.currentThread().getName());
        
        return CompletableFuture.completedFuture(null);
    }

    /**
     * 模拟长时间运行的操作
     */
    private void simulateLongRunningOperation(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
