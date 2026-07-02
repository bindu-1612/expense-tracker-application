package com.bindu.expensetracker.service.impl;

import com.bindu.expensetracker.dto.RegisterRequest;
import com.bindu.expensetracker.entity.User;
import com.bindu.expensetracker.exception.ResourceAlreadyExistsException;
import com.bindu.expensetracker.repository.UserRepository;
import com.bindu.expensetracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User registerUser(RegisterRequest request) {

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new ResourceAlreadyExistsException("Email already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .createdAt(LocalDateTime.now())
                .build();

        return userRepository.save(user);

    }
}