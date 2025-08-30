package com.ecommerce.user.controller;

import com.ecommerce.user.dto.UserResponse;
import com.ecommerce.user.entity.User;
import com.ecommerce.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserRepository userRepository;

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(@AuthenticationPrincipal User user){
        if (user == null){
            return ResponseEntity.status(401).build();
        }
        var dto = UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/internal")
    public ResponseEntity<Void> createUserFromAuth(@RequestBody Map<String, String> body){
        String email = body.get("email");
        String role = body.get("role");
        if (!userRepository.existsByEmail(email)){
            User user =  User.builder()
                    .email(email)
                    .role(role)
                    .build();
            userRepository.save(user);
        }
        return ResponseEntity.ok().build();
    }

}
