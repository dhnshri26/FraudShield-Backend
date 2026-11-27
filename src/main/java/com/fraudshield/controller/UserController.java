
package com.fraudshield.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.fraudshield.entity.User;
import com.fraudshield.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Get logged-in user's profile
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(Authentication authentication) {

        User user = userService.getUserByUsername(
                authentication.getName());

        return ResponseEntity.ok(Map.of(
                "userId", user.getUserId(),
                "username", user.getUsername(),
                "email", user.getEmail(),
                "role", user.getRole(),
                "createdAt", user.getCreatedAt()
        ));
    }

    // Update logged-in user's profile

@PostMapping("/change-password")
public ResponseEntity<?> changePassword(
        Authentication authentication,
        @RequestBody Map<String, String> request) {

    String currentPassword = request.get("currentPassword");
    String newPassword = request.get("newPassword");

    if (currentPassword == null || currentPassword.isBlank()
            || newPassword == null || newPassword.isBlank()) {
        return ResponseEntity.badRequest()
                .body(Map.of("message", "Both passwords are required"));
    }

    userService.changePassword(
            authentication.getName(),
            currentPassword,
            newPassword
    );

    return ResponseEntity.ok(
            Map.of("message", "Password changed successfully")
    );
}

}
