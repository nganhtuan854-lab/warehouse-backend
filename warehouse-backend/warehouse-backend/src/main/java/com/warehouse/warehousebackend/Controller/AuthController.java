package com.warehouse.warehousebackend.Controller;

import com.warehouse.warehousebackend.entity.User;
import com.warehouse.warehousebackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired private UserRepository userRepository;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");
        Map<String, String> response = new HashMap<>();
        User user = userRepository.findByUsername(username).orElse(null);
        if (user != null && user.getPassword().equals(password)) {
            response.put("token", "dummy-token");
        } else {
            response.put("error", "Invalid credentials");
        }
        return response;
    }
}