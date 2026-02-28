package org.pm.stack.authservice.service;

import io.jsonwebtoken.JwtException;
import org.pm.stack.authservice.dto.LoginRequestDTO;
import org.pm.stack.authservice.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    /*Dependency Injection*/
    private final UserService userService;//Instance Variable
    private final PasswordEncoder passwordEncoder;//from security config class
    private final JwtUtil jwtUtil;
    public AuthService(UserService userService,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public Optional<String> authenticate(LoginRequestDTO loginRequestDTO){
        Optional<String> token = userService
                .findByEmail(loginRequestDTO.getEmail())
                .filter(u -> passwordEncoder
                        .matches(loginRequestDTO.getPassword(),u.getPassword()))//If doesn't match -> null
                .map(u -> jwtUtil
                        .generateToken(u.getEmail(), u.getRole()));//Generate Token by using both
        return token;
    }

    public boolean validateToken(String token){

        try {
            jwtUtil.validateToken(token);
            return true;
        }catch (JwtException e){
            return false;
        }
    }
}
