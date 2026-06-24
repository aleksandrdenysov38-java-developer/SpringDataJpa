package com.example.demo.service;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserService(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Transactional
    public User createUserWithPost(CreateUserRequest request) {

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());

        User savedUser = userRepository.save(user);


        switch (request.postTitle()) {
            case null -> throw new IllegalArgumentException("Post name can't be empty");
            case String s when s.equalsIgnoreCase("error") ->
                    throw new RuntimeException("Error simulation, transaction rollback!");
            default -> { /* Everything is okay, go further */ }
        }


        Post post = new Post();
        post.setTitle(request.postTitle());
        post.setContent(request.postContent());
        post.setUser(savedUser);

        postRepository.save(post);

        return savedUser;
    }

    @Transactional(readOnly = true)
    public List<User> getUsersByName(String name) {
        return userRepository.findByName(name);
    }

    @Transactional(readOnly = true)
    public List<User> getUsersByEmailDomain(String domain) {
        return userRepository.findByEmailEndingWith(domain);
    }

    @Transactional(readOnly = true)
    public List<Post> getPostsByUserId(Long userId) {
        return postRepository.findByUserId(userId);
    }
}
