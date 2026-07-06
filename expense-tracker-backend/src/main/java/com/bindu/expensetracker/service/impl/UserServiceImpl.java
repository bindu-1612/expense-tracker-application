package com.bindu.expensetracker.service.impl;

import com.bindu.expensetracker.dto.LoginRequest;
import com.bindu.expensetracker.dto.LoginResponse;
import com.bindu.expensetracker.dto.RegisterRequest;
import com.bindu.expensetracker.entity.User;
import com.bindu.expensetracker.exception.InvalidCredentialsException;
import com.bindu.expensetracker.exception.ResourceAlreadyExistsException;
import com.bindu.expensetracker.jwt.JwtUtil;
import com.bindu.expensetracker.repository.UserRepository;
import com.bindu.expensetracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User registerUser(RegisterRequest request) {

        log.info("Registering user {}", request.getEmail());

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new ResourceAlreadyExistsException("Email already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .createdAt(LocalDateTime.now())
                .build();
        log.info("User {} registered successfully", request.getEmail());

        return userRepository.save(user);

    }

    @Override
    public LoginResponse loginUser(LoginRequest request) {

        log.info("Login attempt for {}", request.getEmail());


        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));



        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            log.warn("Invalid login attempt for {}", request.getEmail());
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getEmail());


        log.info("User {} logged in successfully", request.getEmail());
        return new LoginResponse(
                token,
                "Login successful",
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}