package com.tsm.userregistration.application.service;

import com.tsm.userregistration.domain.model.User;
import com.tsm.userregistration.domain.repository.UserRepository;
import com.tsm.userregistration.domain.exception.UserNotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

   
    public User register(User user) {
        User savedUser = userRepository.save(user);
        return savedUser;
    }

    
    @CacheEvict(value = {"usersById", "usersByEmail"}, key = "#user.userId")
    public User update(User user) {
        return userRepository.update(user);
    }

    
    @Cacheable(value = "usersById", key = "#userId")
    public User getUserById(Integer userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
    }

  
    @Cacheable(value = "usersByEmail", key = "#email")
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
    }

  
    public Optional<User> login(String email, String password) {
        Optional<User> userOpt = userRepository.login(email, password);
        if (userOpt.isEmpty()) {
            throw new UserNotFoundException("Invalid email or password");
        }
        return userOpt;
    }
}
