package Controlllers;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        // Vérifiez les identifiants
        if ("admin".equals(username) && "password".equals(password)) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Login successful");
            return response;
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }
}