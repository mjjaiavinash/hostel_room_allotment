package com.project.hostel_room_allotment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users") // Base mapping
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.registerUser(user);
    }

    /**
     * FIX APPLIED: Renamed mapping to /users/api/all to serve as the dedicated
     * REST API for fetching all users, resolving the Ambiguous Mapping error.
     */
    @GetMapping("/api/all")
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }
}