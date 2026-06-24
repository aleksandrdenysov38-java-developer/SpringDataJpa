package com.example.demo.controller;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserRequest request) {
        User createdUser = userService.createUserWithPost(request);
        return ResponseEntity.ok(createdUser);
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<User>> getByName(@RequestParam String name) {
        return ResponseEntity.ok(userService.getUsersByName(name));
    }

    @GetMapping("/search/email")
    public ResponseEntity<List<User>> getByEmailDomain(@RequestParam String domain) {
        return ResponseEntity.ok(userService.getUsersByEmailDomain(domain));
    }

    @GetMapping("/{userId}/posts")
    public ResponseEntity<List<Post>> getPostsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getPostsByUserId(userId));
    }
}
