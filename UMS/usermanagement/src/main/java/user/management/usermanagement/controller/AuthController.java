package user.management.usermanagement.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import user.management.usermanagement.dto.LoginRequest;
import user.management.usermanagement.dto.RegisterRequest;
import user.management.usermanagement.dto.JwtResponse;
import user.management.usermanagement.service.UserService;

@RestController
@RequestMapping("/api/auth")  // Base path for authentication
public class AuthController {

    @Autowired
    private UserService userService;

    // Register new user
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest dto) {
        String response = userService.registerUser(dto);
        return ResponseEntity.ok(response);
    }

    // Login and get JWT token
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest dto) {
        String token = userService.login(dto);
        return ResponseEntity.ok(new JwtResponse(token));
    }
}
