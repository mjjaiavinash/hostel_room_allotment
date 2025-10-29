package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo; // This remains PRIVATE

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if (user.getRole() != null) {
            user.setRole(user.getRole().toUpperCase());
        } else {
            user.setRole("STUDENT");
        }

        return repo.save(user);
    }

    public User findUserByEmail(String email) {
        return repo.findByEmail(email);
    }

    /** FIX: New public method to access User by ID. **/
    public User findUserById(int id) {
        return repo.findById(id).orElse(null);
    }

    public User save(User user) {
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }
}