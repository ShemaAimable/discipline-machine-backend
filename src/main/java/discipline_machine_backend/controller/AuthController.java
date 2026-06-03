package discipline_machine_backend.controller;

import discipline_machine_backend.dto.LoginRequest;
import discipline_machine_backend.dto.RegisterRequest;
import discipline_machine_backend.dto.AuthResponse;
import discipline_machine_backend.entity.User;
import discipline_machine_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174", "http://localhost:5175"})
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            System.out.println("Register request received for email: " + request.getEmail());
            User user = userService.register(request.getEmail(), request.getPassword(), request.getName());
            AuthResponse response = new AuthResponse(
                "temp-token", 
                user.getEmail(), 
                user.getName(),
                user.getDisciplineScore(), 
                user.getCurrentStreak()
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            System.out.println("Register error: " + e.getMessage());
            return ResponseEntity.badRequest().body("{\"message\": \"" + e.getMessage() + "\"}");
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            System.out.println("Login request received for email: " + request.getEmail());
            User user = userService.authenticate(request.getEmail(), request.getPassword());
            AuthResponse response = new AuthResponse(
                "temp-token", 
                user.getEmail(), 
                user.getName(),
                user.getDisciplineScore(), 
                user.getCurrentStreak()
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            return ResponseEntity.status(401).body("{\"message\": \"" + e.getMessage() + "\"}");
        }
    }
    
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("{\"message\": \"Backend is working!\"}");
    }
}