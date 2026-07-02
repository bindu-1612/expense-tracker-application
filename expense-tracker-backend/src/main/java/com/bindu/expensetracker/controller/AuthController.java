package com.bindu.expensetracker.controller;


import com.bindu.expensetracker.dto.RegisterRequest;
import com.bindu.expensetracker.entity.User;
import com.bindu.expensetracker.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest request){
        User user = userService.registerUser(request);
        return  new ResponseEntity<>("User registered Successfully", HttpStatus.CREATED);
    }
}
