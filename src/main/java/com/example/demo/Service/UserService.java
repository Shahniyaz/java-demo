package com.example.demo.Service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Repository.UserRepository;
import com.example.demo.Entity.*;

import java.util.List;

@Service
@Transactional
public class UserService {
      private final UserRepository repo;

      public UserService(UserRepository repo) {
        this.repo = repo;
    }
      // Create user
    public User createUser(User user) {
        return repo.save(user);
    }

    // Read all users
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // Read by id
    public User getUser(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }
     // Update user
    public User updateUser(Long id, User user) {
        User existing = repo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        existing.setUsername(user.getUsername());
        existing.setPassword(user.getPassword());
        existing.setEmail(user.getEmail());
        return existing; // Transactional saves automatically
    }

    // Delete user
    public void deleteUser(Long id) {
        repo.deleteById(id);
    }

    // Login validation
    public boolean login(String username, String password) {
        return repo.findByUsername(username)
                   .map(user -> user.getPassword().equals(password))
                   .orElse(false);
    }
}
