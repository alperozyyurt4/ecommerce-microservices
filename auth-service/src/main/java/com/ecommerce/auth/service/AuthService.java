package com.ecommerce.auth.service;

import com.ecommerce.auth.client.UserClient;
import com.ecommerce.auth.dto.AuthResponse;
import com.ecommerce.auth.dto.LoginRequest;
import com.ecommerce.auth.dto.RegisterRequest;
import com.ecommerce.auth.entity.Role;
import com.ecommerce.auth.entity.User;
import com.ecommerce.auth.repository.UserRepository;
import com.ecommerce.auth.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserClient userClient;

    public AuthResponse register(RegisterRequest request){

        Role selectedRole = Role.valueOf(request.getRole().toUpperCase());
        var user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(selectedRole)
                .build();

        userRepository.save(user);

        Map<String, String> userMap = new HashMap<>();
        userMap.put("email", user.getEmail());
        userMap.put("role", user.getRole().name());
        userClient.createUser(userMap);

        var jwt = jwtService.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponse(jwt);
    }

    public AuthResponse login(LoginRequest request){
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        }
        catch (AuthenticationException e){
                throw new RuntimeException("Geçersiz kullanıcı adı veya şifre");
        }

        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        var jwt = jwtService.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponse(jwt);
    }

}
